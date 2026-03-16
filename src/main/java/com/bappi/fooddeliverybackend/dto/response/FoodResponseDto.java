package com.bappi.fooddeliverybackend.dto.response;

import lombok.Builder;

@Builder
public record FoodResponseDto(
        String id,
        String name,
        double price,
        String message
){}
