package com.ankitPracticeSpring.restaurantListing.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ankitPracticeSpring.restaurantListing.entity.Restaurant;

@Repository
public interface RestautantRepo extends JpaRepository<Restaurant, Long> {
}
