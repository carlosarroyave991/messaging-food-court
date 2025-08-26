package com.foodCourt.Messaging.domain.usecase;

import com.foodCourt.Messaging.domain.model.SmsMessage;
import com.foodCourt.Messaging.domain.spi.ISmsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class MessagingUseCaseTest {

    @Mock
    private ISmsService smsService;

    private MessagingUseCase messagingUseCase;

    @BeforeEach
    void setUp() {
        messagingUseCase = new MessagingUseCase(smsService);
    }

    @Test
    void sendMessage_ShouldCallSmsServiceOnce() {
        // Given
        SmsMessage smsMessage = new SmsMessage("+573186301835", "Test message");

        // When
        messagingUseCase.sendMessage(smsMessage);

        // Then
        verify(smsService, times(1)).sendSms(smsMessage);
    }

    @Test
    void sendMessage_WithDifferentPhoneNumber_ShouldCallSmsService() {
        // Given
        SmsMessage smsMessage = new SmsMessage("+1234567890", "Order ready");

        // When
        messagingUseCase.sendMessage(smsMessage);

        // Then
        verify(smsService).sendSms(smsMessage);
    }

    @Test
    void sendMessage_WithLongMessage_ShouldCallSmsService() {
        // Given
        String longMessage = "Su pedido del restaurante Kentuki está listo para recoger. Código: 123456";
        SmsMessage smsMessage = new SmsMessage("+573186301835", longMessage);

        // When
        messagingUseCase.sendMessage(smsMessage);

        // Then
        verify(smsService).sendSms(smsMessage);
    }
}