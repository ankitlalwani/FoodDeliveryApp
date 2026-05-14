package com.ankitPracticeSpring.restaurantListing.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ankitPracticeSpring.restaurantListing.dto.RestaurantDTO;
import com.ankitPracticeSpring.restaurantListing.entity.Restaurant;
import com.ankitPracticeSpring.restaurantListing.service.RestaurantService;

@RestController
@ResponseBody
@RequestMapping("/restaurant")
public class RestaurantController {
    @Autowired
    RestaurantService restaurantService;
    
    @GetMapping("/fetchAllRestaurants")
    public ResponseEntity<List<RestaurantDTO>> fetchAllRestaurants(){
        List<RestaurantDTO> allRestaurants = restaurantService.findAllRestaurants();
        return new  ResponseEntity<>(allRestaurants, HttpStatus.OK);
    }
    
    @PostMapping("/addNewrestaurant")
    public ResponseEntity<RestaurantDTO> addNewRestaurant(@RequestBody RestaurantDTO restaurantDTO){
        return restaurantService.saveNewRestaurant(restaurantDTO);
    }
    
    @GetMapping ("/getRestaurantInfo/{id}")
    public ResponseEntity<RestaurantDTO> getRestaurantInfo(@PathVariable Long id){
        return restaurantService.fetchRestaurantById(id);
    }

}
