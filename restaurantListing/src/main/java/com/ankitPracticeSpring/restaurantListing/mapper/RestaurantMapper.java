package com.ankitPracticeSpring.restaurantListing.mapper;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.ankitPracticeSpring.restaurantListing.dto.RestaurantDTO;
import com.ankitPracticeSpring.restaurantListing.entity.Restaurant;

@Mapper
public interface RestaurantMapper {
    
    RestaurantMapper INSTANCE = Mappers.getMapper(RestaurantMapper.class);
    
    Restaurant mapRestaurantDTOtoRestaurant(RestaurantDTO restaurantDTO);
    
    RestaurantDTO mapRestauranttoRestaurantDTO(Restaurant restaurant);
}
