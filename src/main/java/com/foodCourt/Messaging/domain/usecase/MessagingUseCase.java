package com.foodCourt.Messaging.domain.usecase;

import com.foodCourt.Messaging.domain.api.IMessagingServicePort;
import com.foodCourt.Messaging.domain.model.SmsMessage;
import com.foodCourt.Messaging.domain.spi.ISmsService;

public class MessagingUseCase implements IMessagingServicePort {
    
    private final ISmsService smsService;
    
    public MessagingUseCase(ISmsService smsService) {
        this.smsService = smsService;
    }
    
    @Override
    public void sendMessage(SmsMessage smsMessage) {
        smsService.sendSms(smsMessage);
    }
}