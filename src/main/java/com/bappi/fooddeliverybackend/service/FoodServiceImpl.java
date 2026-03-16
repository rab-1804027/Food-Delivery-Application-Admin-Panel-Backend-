package com.bappi.fooddeliverybackend.service;

import com.bappi.fooddeliverybackend.dto.response.FoodResponseDto;
import com.bappi.fooddeliverybackend.entity.FoodInfo;
import com.bappi.fooddeliverybackend.mapper.FoodMapper;
import com.bappi.fooddeliverybackend.repository.FoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FoodServiceImpl implements com.bappi.fooddeliverybackend.service.interfaces.FoodService {

    private final FoodRepository foodRepository;
    private final FoodMapper foodMapper;

    @Override
    public FoodResponseDto addFood(FoodInfo foodInfo) {
        FoodInfo newFoodInfo = foodRepository.save(foodInfo);
        return foodMapper.toDto(newFoodInfo);
    }
}
