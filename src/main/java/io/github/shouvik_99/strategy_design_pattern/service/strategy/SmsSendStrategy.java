package io.github.shouvik_99.strategy_design_pattern.service.strategy;

import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import io.github.shouvik_99.strategy_design_pattern.configuration.sms.TwilioProperties;
import io.github.shouvik_99.strategy_design_pattern.enums.NotificationType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SmsSendStrategy implements NotificationStrategy {

    private final TwilioProperties properties;

    @Override
    public NotificationType getNotificationType() {
        return NotificationType.SMS;
    }

    @Override
    public void sendNotification(String to, String subject, String message) {
        Message.creator(
                new com.twilio.type.PhoneNumber(to),
                properties.getMessageServiceSid(),
                message)
                .create();
    }
}

