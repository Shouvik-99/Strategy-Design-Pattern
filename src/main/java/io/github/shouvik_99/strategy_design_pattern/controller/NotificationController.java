package io.github.shouvik_99.strategy_design_pattern.controller;

import io.github.shouvik_99.strategy_design_pattern.model.NotificationRequest;
import io.github.shouvik_99.strategy_design_pattern.service.NotificationService;
import io.github.shouvik_99.strategy_design_pattern.service.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping(path = "/send")
    public ResponseEntity<?> sendNotification(@RequestBody NotificationRequest request) {
        try {
            List<String> response = RegistrationService.USER_ID_TO_USER_MAP.values()
                    .stream().map(user ->
                            notificationService.sendNotification(user, request.getBody(), request.getSubject()))
                    .toList();;
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to send notification: " + e.getMessage());
        }
    }
}
