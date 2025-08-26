package com.foodCourt.Messaging.application.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SmsNotificationRequest {
    private String phone;
    //private String restaurantName;
    private String message;
}