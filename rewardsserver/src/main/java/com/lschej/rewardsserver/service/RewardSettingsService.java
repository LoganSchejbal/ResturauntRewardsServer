package com.lschej.rewardsserver.service;

import java.math.BigDecimal;
import java.util.Optional;

import com.lschej.rewardsserver.data.RewardSettings;
import com.lschej.rewardsserver.repository.RewardSettingsRepository;

public class RewardSettingsService {

    private final RewardSettingsRepository repository;
    private static final BigDecimal DEFAULT_POINTS_RATIO = BigDecimal.TEN;
    private static final int DEFAULT_POINTS_LIFETIME = 120;

    public RewardSettingsService() {
        this.repository = new RewardSettingsRepository();
    }

    public RewardSettings getSettings() {
        Optional<RewardSettings> existingSettings = repository.retrieveRewardSettings();
        if (existingSettings.isPresent()) {
            return existingSettings.get();
        }

        RewardSettings defaults = new RewardSettings(
                DEFAULT_POINTS_RATIO,
                DEFAULT_POINTS_LIFETIME
        );
        repository.createRewardSettings(defaults);

        return repository.retrieveRewardSettings().orElseThrow(() -> new IllegalStateException(
                "Reward settings were not present after initialization."
        ));
    }

    public void updateSettings(BigDecimal pointsRatio, int pointsLifetime) {
        repository.updateRewardSettings(new RewardSettings(
                pointsRatio,
                pointsLifetime)
        );
    }
}
