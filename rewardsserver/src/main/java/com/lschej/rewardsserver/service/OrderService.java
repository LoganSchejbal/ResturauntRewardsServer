package com.lschej.rewardsserver.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.lschej.rewardsserver.data.Order;
import com.lschej.rewardsserver.repository.OrderRepository;

public class OrderService {

    private final OrderRepository repository;
    private final RewardSettingsService settingsService;

    public OrderService(RewardSettingsService settingsService) {
        this.repository = new OrderRepository();
        this.settingsService = settingsService;
    }

    public void addOrder(String memberPhoneNumber, int orderNumber, LocalDate orderDate, BigDecimal total) {
        int id = Integer.parseInt(orderDate.format(DateTimeFormatter.BASIC_ISO_DATE) + orderNumber);
        Order order = new Order(id,
                orderNumber,
                orderDate,
                total,
                total.multiply(settingsService.getSettings().getPointsRatio())
                        .setScale(0, RoundingMode.HALF_UP)
                        .intValueExact(),
                0
        );

        repository.create(order, memberPhoneNumber);
    }

    public List<Order> getFullOrderHstory(String memberPhoneNumber) {
        return repository.retireveAll(memberPhoneNumber);
    }

    public List<Order> getRecentOrderHistory(String memberPhoneNumber) {
        List<Order> orders = repository.retireveAll(memberPhoneNumber);
        List<Order> recentOrders = new ArrayList<>();
        LocalDate expiriationDate = LocalDate.now()
                .minusDays(settingsService.getSettings().getPointsLifetime());
        for (Order order : orders) {
            if (order.getOrderDate().isBefore(expiriationDate)) {
                recentOrders.add(order);
            }
        }

        return recentOrders;
    }

    public void deleteOrder(int uniqueId) {
        repository.delete(uniqueId);
    }

    public List<Order> usePoints(String memberPhoneNumber, int points) {
        List<Order> orders = getRecentOrderHistory(memberPhoneNumber);

        orders.sort(Comparator.comparing(Order::getOrderDate).thenComparing(Order::getOrderNumber));

        Map<Integer, Integer> pointsToDeduct = new LinkedHashMap<>();

        for (Order order : orders) {
            if (order.getPoints() > 0) {
                int pointsToRedeemOnThisOrder = Math.min(points, order.getPoints());

                if (pointsToRedeemOnThisOrder > 0) {
                    pointsToDeduct.put(order.getId(), pointsToRedeemOnThisOrder);
                    points -= pointsToRedeemOnThisOrder;
                }

                if (points == 0) {
                    break;
                }
            }
        }

        if (points > 0) {
            throw new IllegalArgumentException("Insufficient Balace");
        }

        repository.bulkUpdateOrderPoints(pointsToDeduct);

        return getRecentOrderHistory(memberPhoneNumber);
    }
}
