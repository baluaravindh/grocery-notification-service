package com.balu.grocery_notification_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderMessageDTO {

    private Long orderId;
    private Long customerId;
    private String customerName;
    private BigDecimal totalAmount;
    private String deliveryAddress;
    private int itemCount;
    private String status;
}
