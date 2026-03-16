package com.bappi.fooddeliverybackend.repository;

import com.bappi.fooddeliverybackend.entity.FoodInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public interface FoodRepository extends MongoRepository<FoodInfo, String> {

}
