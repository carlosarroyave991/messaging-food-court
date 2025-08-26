package com.foodCourt.Messaging.domain.api;

import com.foodCourt.Messaging.domain.model.SmsMessage;

public interface IMessagingServicePort {
    void sendMessage(SmsMessage smsMessage);
}