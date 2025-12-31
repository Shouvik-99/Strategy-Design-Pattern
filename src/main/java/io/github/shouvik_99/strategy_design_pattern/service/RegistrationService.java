package io.github.shouvik_99.strategy_design_pattern.service;

import io.github.shouvik_99.strategy_design_pattern.model.User;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class RegistrationService {

    public static Map<String, User> USER_ID_TO_USER_MAP = new HashMap<>();

    public String createUser(User user) {
        USER_ID_TO_USER_MAP.put(user.getId(), user);
        return user.getId();
    }
}
