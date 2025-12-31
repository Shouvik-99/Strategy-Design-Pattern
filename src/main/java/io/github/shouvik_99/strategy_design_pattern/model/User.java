package io.github.shouvik_99.strategy_design_pattern.model;

import io.github.shouvik_99.strategy_design_pattern.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private String id;
    private String name;
    private String email;
    private String phoneNumber;
    private List<NotificationType> preferNotificationTypes;
}
