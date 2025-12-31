package io.github.shouvik_99.strategy_design_pattern.service.strategy;

import io.github.shouvik_99.strategy_design_pattern.enums.NotificationType;

public interface NotificationStrategy {
    NotificationType getNotificationType();
    void sendNotification(String to, String subject, String body);
}
