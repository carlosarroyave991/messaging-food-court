package com.foodCourt.Messaging.domain.spi;

import com.foodCourt.Messaging.domain.model.SmsMessage;

public interface ISmsService {
    void sendSms(SmsMessage smsMessage);
}