package com.food.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.food.entity.Food;
import com.food.service.FoodService;

// we have two handlers one to display and one to save
@Controller
@RequestMapping("/food") // one of the core annotation in MVC defines root path OR Base Path and capable
							// of handling all types of requests
public class FoodController {

	@Autowired
	FoodService fService;

	@GetMapping("/add-form")
	// @RequestMapping(method = RequestMethod.GET) Deprecated
	public String addFoodForm() {

		return "add-food";
	}

	@PostMapping("/save")
	public String saveFood(@ModelAttribute Food food) {

		fService.saveFood(food);
		return "redirect:/food/view-food"; // Redirect to view handler
	}

	@GetMapping("/view-food")
	public String viewAllFood(Model model) {
		model.addAttribute("foodlist", fService.getAllFood());
		return "Dashboard";
	}

	// <a herf = "/edit-form?id=<%= food.getId()"> Query Parameter
	// = "/food/edit-form/1" giving direct value which into URL which is path
	// variable

	@GetMapping("/edit-form/{id}") // @PathVaribale binds the URL id into INTEGER id here
	public String editFoodForm(@PathVariable Integer id, Model model) {
		model.addAttribute("editfood", fService.getFoodById(id));
		return "edit-form";
	}
	
	
//	@GetMapping("/delete-food/{id}")  if variable name change we explicitly write that 
//	public String deleteFood(@PathVariable("id") Integer fid) {
//		fService.deleteFoodById(fid);
//		return "redirect:/food/view-food";
//	}
	
	@GetMapping("/delete-food/{id}")
	public String deleteFood(@PathVariable Integer id) {
		fService.deleteFoodById(id);
		return "redirect:/food/view-food";
	}

}
