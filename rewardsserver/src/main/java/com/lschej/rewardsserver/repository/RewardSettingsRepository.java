package com.lschej.rewardsserver.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    RewardSettings settings = new RewardSettings(
                            results.getBigDecimal("PointsRatio"),
                            results.getInt("PointsLifetime")
                    );
                    logger.info("Settings Retrieved");
                    return Optional.of(settings);
                }

                logger.info("Settings retireval failed");
                return Optional.empty();
            }
        } catch (Exception e) {
            String message = "Sql Exceptiion:" + e;
            logger.warning(message);

            return Optional.empty();
        }
    }

    public void updateSettings(RewardSettings settings) {
        String sql = """
            UPDATE RewardSettings
            SET PointsRatio = ?
                PointsLifetime = ?
            Where SettingsID = 1
        """;

        try (Connection connection = DatabaseController.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBigDecimal(1, settings.getPointsRatio());
            statement.setInt(2, settings.getPointsLifetime());

            statement.executeQuery();

            logger.info("Settings Updated");
        } catch (Exception e) {
            String message = "Sql Exception: " + e;
            logger.warning(message);
        }
    }

    public void deleteSettings(RewardSettings settings) {
        String sql = """
            DELETE FROM RewardSettigns
            WHERE SettingsID = 1
        """;

        try (Connection connection = DatabaseController.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeQuery();

            logger.warning("Settings succesfully deleted in database");
        } catch (Exception e) {
            String message = "Sql Exception: " + e;
            logger.warning(message);
        }
    }
}
