package com.bappi.fooddeliverybackend.dto.request;

public record FoodCreateRequestDto(
        String name,
        String description,
        String category,
        double price
){}
