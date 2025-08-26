package com.foodCourt.Messaging.infraestructure.output;

import com.foodCourt.Messaging.domain.model.SmsMessage;
import com.foodCourt.Messaging.domain.spi.ISmsService;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
public class TwilioSmsService implements ISmsService {
    
    @Value("${twilio.account.sid}")
    private String accountSid;
    
    @Value("${twilio.auth.token}")
    private String authToken;
    
    @Value("${twilio.phone.number}")
    private String fromPhoneNumber;

    
    @Override
    public void sendSms(SmsMessage smsMessage) {
        Message.creator(
            new PhoneNumber(smsMessage.getPhoneNumber()),
            new PhoneNumber(fromPhoneNumber),
            smsMessage.getMessage()
        ).create();
    }
}