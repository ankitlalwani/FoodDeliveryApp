package com.ankitPracticeSpring.restaurantListing.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ankitPracticeSpring.restaurantListing.dto.RestaurantDTO;
import com.ankitPracticeSpring.restaurantListing.entity.Restaurant;
import com.ankitPracticeSpring.restaurantListing.mapper.RestaurantMapper;
import com.ankitPracticeSpring.restaurantListing.repo.RestautantRepo;

@Service
public class RestaurantService {
    
    @Autowired
    RestautantRepo restaurantRepo;
    
    public List<RestaurantDTO> findAllRestaurants() {
        List<Restaurant> restaurants = restaurantRepo.findAll();
        
        //map the restaurants to restaurantDTO.
        return restaurants.stream()
            .map(RestaurantMapper.INSTANCE::mapRestauranttoRestaurantDTO)
            .toList();
    }
    
    public ResponseEntity<RestaurantDTO> saveNewRestaurant(RestaurantDTO restaurantDTO) {
        Restaurant restaurant = restaurantRepo.save(RestaurantMapper.INSTANCE.mapRestaurantDTOtoRestaurant(restaurantDTO));
        return ResponseEntity.ok(RestaurantMapper.INSTANCE.mapRestauranttoRestaurantDTO(restaurant));
    }
    
    public ResponseEntity<RestaurantDTO> fetchRestaurantById(Long id) {
        Optional<Restaurant> restaurant = restaurantRepo.findById(id);
        return restaurant
            .map(value -> ResponseEntity.ok(RestaurantMapper.INSTANCE.mapRestauranttoRestaurantDTO(value)))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
