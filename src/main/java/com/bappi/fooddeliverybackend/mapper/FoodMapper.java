package com.bappi.fooddeliverybackend.mapper;

import com.bappi.fooddeliverybackend.dto.request.FoodCreateRequestDto;
import com.bappi.fooddeliverybackend.dto.response.FoodResponseDto;
import com.bappi.fooddeliverybackend.entity.FoodInfo;
import com.bappi.fooddeliverybackend.utils.Constant;
import org.bson.types.Binary;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class FoodMapper {

    public FoodInfo toEntity(FoodCreateRequestDto foodCreateRequestDto, MultipartFile image) throws Exception{
        return FoodInfo.builder()
                .name(foodCreateRequestDto.name())
                .description(foodCreateRequestDto.description())
                .category(foodCreateRequestDto.category())
                .price(foodCreateRequestDto.price())
                .image(new Binary(image.getBytes()))
                .build();
    }

    public FoodResponseDto toDto(FoodInfo foodInfo){
        return FoodResponseDto.builder()
                .id(foodInfo.getId())
                .name(foodInfo.getName())
                .price(foodInfo.getPrice())
                .message(Constant.Message.FOOD_CREATED_RESPONSE)
                .build();
    }
}
