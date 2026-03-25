package com.food.service;

import java.util.List;

import com.food.entity.Food;

public interface FoodService {
	
	void saveFood(Food food); 
		
	List<Food> getAllFood();
	
	Food getFoodById(Integer fId);
	
	
	void deleteFoodById(Integer fId);
	
	

}
