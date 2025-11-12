package com.sahara.SpringEcom.Entity.Dto;

public record OrderItemRequest(
        int productId,
        int quantity
) { }
