package com.bappi.fooddeliverybackend.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.bson.types.Binary;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.lang.annotation.Documented;

@Data
@Builder
@AllArgsConstructor
@Document(collation = "Foods")
public class FoodInfo {
    @Id
    private String id;

    private String name;
    private String description;
    private String category;
    private double price;

    @Field("image")
    private Binary image;
}
