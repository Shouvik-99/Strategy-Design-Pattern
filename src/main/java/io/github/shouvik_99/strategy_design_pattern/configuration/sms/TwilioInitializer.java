package io.github.shouvik_99.strategy_design_pattern.configuration.sms;

import com.twilio.Twilio;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TwilioInitializer {

    private final TwilioProperties properties;

    @PostConstruct
    public void init() {
        Twilio.init(
                properties.getAccountSid(),
                properties.getAuthToken()
        );
    }
}
