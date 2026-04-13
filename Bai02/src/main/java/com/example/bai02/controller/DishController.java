package com.example.bai02.controller;

import com.example.bai02.model.entity.Category;
import com.example.bai02.model.entity.Dish;
import com.example.bai02.service.CategoryService;
import com.example.bai02.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/dish")
public class DishController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private DishService dishService;

    // ✅ dùng cho tất cả view (Add, Edit, Search)
    @ModelAttribute("categories")
    public List<Category> getCategories() {
        return categoryService.findAll();
    }

    // ================= ADD =================

    @GetMapping("/add")
    public String showAddForm() {
        return "dish/add";
    }

    @PostMapping("/add")
    public String addDish(Dish dish) {
        dishService.save(dish);
        return "redirect:/dish/search";
    }

    // ================= EDIT =================

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("dish", dishService.findById(id));
        return "dish/edit";
    }

    @PostMapping("/edit")
    public String updateDish(Dish dish) {
        dishService.update(dish);
        return "redirect:/dish/search";
    }

    // ================= SEARCH =================

    @GetMapping("/search")
    public String search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer categoryId,
            Model model
    ) {
        List<Dish> result = dishService.search(keyword, categoryId);
        model.addAttribute("dishes", result);
        return "dish/search";
    }
}