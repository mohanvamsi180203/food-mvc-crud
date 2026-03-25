package com.food.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.food.entity.Food;

public interface FoodRepo extends JpaRepository<Food, Integer> {

	
	
}
