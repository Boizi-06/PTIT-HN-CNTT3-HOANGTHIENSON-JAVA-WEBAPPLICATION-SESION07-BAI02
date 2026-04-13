package com.example.bai02.service;



import com.example.bai02.model.entity.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {

    private List<Dish> dishes = new ArrayList<>();
    private int currentId = 1;

    public List<Dish> findAll() {
        return dishes;
    }

    public Dish findById(int id) {
        return dishes.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void save(Dish dish) {
        dish.setId(currentId++);
        dishes.add(dish);
    }

    public void update(Dish dish) {
        Dish old = findById(dish.getId());
        if (old != null) {
            old.setName(dish.getName());
            old.setPrice(dish.getPrice());
            old.setCategoryId(dish.getCategoryId());
        }
    }

    public List<Dish> search(String keyword, Integer categoryId) {
        return dishes.stream()
                .filter(d ->
                        (keyword == null || d.getName().toLowerCase().contains(keyword.toLowerCase()))
                                && (categoryId == null || categoryId == 0 || d.getCategoryId() == categoryId)
                )
                .toList();
    }
}