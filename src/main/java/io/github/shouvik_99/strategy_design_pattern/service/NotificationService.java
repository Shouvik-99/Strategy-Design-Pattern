package io.github.shouvik_99.strategy_design_pattern.service;

import io.github.shouvik_99.strategy_design_pattern.enums.NotificationType;
import io.github.shouvik_99.strategy_design_pattern.model.User;
import io.github.shouvik_99.strategy_design_pattern.service.strategy.NotificationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class NotificationService {

    private final Map<NotificationType, NotificationStrategy> notificationServiceStrategyMap;

    public String sendNotification(User user, String message, String subject) {
        return Optional.ofNullable(user.getPreferNotificationTypes())
                .map(preferNotificationTypes ->
                        triggerNotification(user, message, subject, preferNotificationTypes))
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + user.getId()));
    }

    private String triggerNotification(User user, String message,
                                       String subject, List<NotificationType> notificationTypes) {
        notificationTypes.forEach(notificationType ->
                notificationServiceStrategyMap.get(notificationType)
                        .sendNotification(determineSendTo(user, notificationType), subject, message));
        return "Notifications sent for user: " + user.getId();
    }

    private String determineSendTo(User user, NotificationType notificationType) {
        return switch (notificationType) {
            case EMAIL -> user.getEmail();
            case SMS -> user.getPhoneNumber();
        };
    }
}
