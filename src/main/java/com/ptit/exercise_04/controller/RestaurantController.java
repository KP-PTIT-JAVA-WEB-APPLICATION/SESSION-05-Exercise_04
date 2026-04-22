package com.ptit.exercise_04.controller;

import com.ptit.exercise_04.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RestaurantController {

    private final DishService dishService;

    @Autowired
    public RestaurantController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/menu";
    }

    @GetMapping("/menu")
    public String showMenu(Model model) {
        model.addAttribute("dishes", dishService.getAllDishes());
        return "dish-list";
    }

    @GetMapping("/contact")
    public String showContact() {
        return "contact";
    }
}