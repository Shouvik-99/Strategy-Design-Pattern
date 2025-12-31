package io.github.shouvik_99.strategy_design_pattern.configuration.sms;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "spring.twilio")
public class TwilioProperties {
    private String accountSid;
    private String authToken;
    private String phoneNumber;
    private String messageServiceSid;
}
