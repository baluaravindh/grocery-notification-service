package com.balu.grocery_notification_service.messaging;

import com.balu.grocery_notification_service.dto.OrderMessageDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderNotificationConsumer {

    @Value("${rabbitmq.queue.order}")
    private String orderQueue;

    // Listen to order queue and process incoming messages
    @RabbitListener(queues = "${rabbitmq.queue.order}")
    public void consumeOrderMessage(OrderMessageDTO message) {
        log.info("------ NEW ORDER NOTIFICATION ------");
        log.info("Order ID     : {}", message.getOrderId());
        log.info("Customer ID  : {}", message.getCustomerId());
        log.info("Total Amount : {}", message.getTotalAmount());
        log.info("Address      : {}", message.getDeliveryAddress());
        log.info("Items Count  : {}", message.getItemCount());
        log.info("Status       : {}", message.getStatus());
        log.info("------------------------------------");
    }
}
