package com.food.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.entity.Food;
import com.food.repository.FoodRepo;

@Service
public class FoodServiceImpl implements FoodService{

	@Autowired
	FoodRepo fRepo;

	@Override
	public void saveFood(Food food) {
		
		fRepo.save(food);
	}

	@Override
	public List<Food> getAllFood() {
		
		return fRepo.findAll();
	}

	@Override
	public Food getFoodById(Integer fId) {
		
		return fRepo.findById(fId).get();
	}

	@Override
	public void deleteFoodById(Integer fId) {
		fRepo.deleteById(fId);
		
	}
	

}
