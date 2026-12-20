package com.lschej.rewardsserver.data;

import java.math.BigDecimal;

public class RewardSettings {

    private BigDecimal pointsRatio;
    private int pointsLifetime;

    public RewardSettings(BigDecimal pointsRatio, int pointsLifetime) {
        if (pointsRatio.signum() < 0) {
            throw new IllegalArgumentException("Points Ratio cannot be less than 0");
        }
        if (pointsLifetime < 1) {
            throw new IllegalArgumentException("Points lifetime cannot be less than 1");
        }
        this.pointsRatio = pointsRatio;
        this.pointsLifetime = pointsLifetime;
    }

    public void update(RewardSettings newSettings) {
        this.pointsRatio = newSettings.getPointsRatio();
        this.pointsLifetime = newSettings.getPointsLifetime();
    }

    public BigDecimal getPointsRatio() {
        return pointsRatio;
    }

    public int getPointsLifetime() {
        return pointsLifetime;
    }

    public void setPointsRatio(BigDecimal pointsRatio) {
        if (pointsRatio.signum() < 0) {
            throw new IllegalArgumentException("Points Ratio cannot be less than 0");
        }
        this.pointsRatio = pointsRatio;
    }

    public void setPointsLifetime(int pointsLifetime) {
        if (pointsLifetime < 1) {
            throw new IllegalArgumentException("Points lifetime cannot be less than 1");
        }
        this.pointsLifetime = pointsLifetime;
    }
}
