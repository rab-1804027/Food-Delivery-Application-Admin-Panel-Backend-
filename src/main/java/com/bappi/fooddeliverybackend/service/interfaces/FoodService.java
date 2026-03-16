package com.bappi.fooddeliverybackend.service.interfaces;

import com.bappi.fooddeliverybackend.dto.response.FoodResponseDto;
import com.bappi.fooddeliverybackend.entity.FoodInfo;

public interface FoodService {

    FoodResponseDto addFood(FoodInfo foodInfo);
}
