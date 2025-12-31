package io.github.shouvik_99.strategy_design_pattern.configuration;

import io.github.shouvik_99.strategy_design_pattern.enums.NotificationType;
import io.github.shouvik_99.strategy_design_pattern.service.strategy.NotificationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
@RequiredArgsConstructor
public class NotificationStrategyConfiguration {

    private final List<NotificationStrategy> notificationServiceList;

    @Bean
    public Map<NotificationType, NotificationStrategy> notificationServiceStrategyMap() {
        return notificationServiceList.stream()
                .collect(
                        java.util.stream.Collectors.toMap(
                                NotificationStrategy::getNotificationType,
                                service -> service
                        )
                );
    }
}
