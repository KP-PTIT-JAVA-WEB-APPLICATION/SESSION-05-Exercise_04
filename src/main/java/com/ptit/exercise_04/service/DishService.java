package com.ptit.exercise_04.service;

import com.ptit.exercise_04.model.Dish;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class DishService {
    public List<Dish> getAllDishes() {
        return Arrays.asList(
            new Dish(1, "Phở Bò Kobe", 95000),
            new Dish(2, "Cơm Tấm Sườn Bì", 45000),
            new Dish(3, "Bún Bò Huế", 55000)
        );
    }
}