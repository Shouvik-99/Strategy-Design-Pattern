package io.github.shouvik_99.strategy_design_pattern.controller;

import io.github.shouvik_99.strategy_design_pattern.model.User;
import io.github.shouvik_99.strategy_design_pattern.service.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping(path = "/user")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        return ResponseEntity.ok(registrationService.createUser(user));
    }
}
