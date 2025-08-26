package com.foodCourt.Messaging.application.handler.impl;

import com.foodCourt.Messaging.application.dto.request.SmsNotificationRequest;
import com.foodCourt.Messaging.application.handler.ISmsHandler;
import com.foodCourt.Messaging.application.mapper.SmsMapper;
import com.foodCourt.Messaging.domain.api.IMessagingServicePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SmsHandler implements ISmsHandler {
    
    private final IMessagingServicePort messagingServicePort;
    private final SmsMapper smsMapper;
    
    public void sendSms(SmsNotificationRequest request) {
        messagingServicePort.sendMessage(smsMapper.toSmsMessage(request));
    }
}