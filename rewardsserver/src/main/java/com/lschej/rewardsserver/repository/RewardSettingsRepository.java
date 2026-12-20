package com.lschej.rewardsserver.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.logging.Logger;
import java.util.Optional;

import com.lschej.rewardsserver.data.RewardSettings;
import com.lschej.rewardsserver.database.DatabaseController;

public class RewardSettingsRepository {

    Logger logger = Logger.getLogger(RewardSettingsRepository.class.getName());

    public void createRewardSettings(RewardSettings settings) {
        String sql = """
            INSERT INTO RewardSettings
                (SettingsID, PointsRatio, PointsLifetime)
            VALUES ?, ?, ?
        """;

        try (Connection connection = DatabaseController.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, 1);
            statement.setBigDecimal(2, settings.getPointsRatio());
            statement.setInt(3, settings.getPointsLifetime());

            statement.executeQuery();

            logger.info("Created Reward Settings Row");
        } catch (Exception e) {
            String message = "SQL Exception = " + e;
            logger.warning(message);
        }
    }

    public Optional<RewardSettings> retrieveRewardSettings() {
        String sql = """
            SELECT PointsRatio, PointsLifetime
            FROM RewardSettings
            WHERE SettingsID = 1
        """;

        try (Connection connection = DatabaseController.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

        }
    }
}
