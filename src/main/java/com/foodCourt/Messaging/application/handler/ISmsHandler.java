package com.foodCourt.Messaging.application.handler;

import com.foodCourt.Messaging.application.dto.request.SmsNotificationRequest;

public interface ISmsHandler {
    void sendSms(SmsNotificationRequest request);
}