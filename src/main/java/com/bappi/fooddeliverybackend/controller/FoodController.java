package com.bappi.fooddeliverybackend.controller;

import com.bappi.fooddeliverybackend.dto.request.FoodCreateRequestDto;
import com.bappi.fooddeliverybackend.dto.response.FoodResponseDto;
import com.bappi.fooddeliverybackend.entity.FoodInfo;
import com.bappi.fooddeliverybackend.mapper.FoodMapper;
import com.bappi.fooddeliverybackend.service.FoodServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodServiceImpl foodService;
    private final FoodMapper foodMapper;

    @Operation(description = "Create Food")
    @ApiResponse()
    @PostMapping(value = "/", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<FoodResponseDto> addFood(@Parameter(name = "Food Info")
                                                   @RequestPart("food") String food,
                                                   @Parameter(name = "Image")
                                                   @RequestPart("file") MultipartFile image) throws Exception{
        FoodCreateRequestDto foodCreateRequestDto = null;
        System.out.println(food);
//        FoodInfo foodInfo = foodMapper.toEntity(foodCreateRequestDto, image);
//        FoodResponseDto foodResponse = foodService.addFood(foodInfo);
//
//        return new ResponseEntity<FoodResponseDto>(foodResponse,HttpStatus.CREATED);
        return null;
    }

}
