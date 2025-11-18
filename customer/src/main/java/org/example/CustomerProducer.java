package org.example;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerProducer {

    private final RabbitTemplate rabbitTemplate;

    public void sendSuccessNotification(Integer customerId) {
        String notificationMessage = String.format("Customer %d successfully passed the fraud check.", customerId);

        rabbitTemplate.convertAndSend(
                CustomerConfig.EXCHANGE_NAME,
                CustomerConfig.ROUTING_KEY,
                notificationMessage
        );
    }
}