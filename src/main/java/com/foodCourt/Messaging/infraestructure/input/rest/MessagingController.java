package com.foodCourt.Messaging.infraestructure.input.rest;

import com.foodCourt.Messaging.application.dto.request.SmsNotificationRequest;
import com.foodCourt.Messaging.application.handler.ISmsHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/sms")
@RequiredArgsConstructor
@Tag(name = "SMS", description = "Operaciones para envío de mensajes SMS")
public class MessagingController {
    
    private final ISmsHandler smsHandler;
    
    @PostMapping("/send")
    @Operation(summary = "Enviar SMS", description = "Envía un mensaje SMS usando Twilio")
    public ResponseEntity<String> sendSms(@RequestBody SmsNotificationRequest request) {
        smsHandler.sendSms(request);
        return ResponseEntity.ok("SMS enviado exitosamente");
    }
}