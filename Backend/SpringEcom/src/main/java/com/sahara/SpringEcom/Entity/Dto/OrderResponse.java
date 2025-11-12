package com.sahara.SpringEcom.Entity.Dto;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
        String orderId,
        String customerName,
        String email,
        String Status,
        LocalDate orderDate,
        List<OrderItemResponse> items
) {
}
