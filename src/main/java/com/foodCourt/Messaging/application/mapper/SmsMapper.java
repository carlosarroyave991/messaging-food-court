package com.foodCourt.Messaging.application.mapper;

import com.foodCourt.Messaging.application.dto.request.SmsNotificationRequest;
import com.foodCourt.Messaging.domain.model.SmsMessage;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SmsMapper {
    
    @Mapping(source = "phone", target = "phoneNumber")
    SmsMessage toSmsMessage(SmsNotificationRequest request);
}