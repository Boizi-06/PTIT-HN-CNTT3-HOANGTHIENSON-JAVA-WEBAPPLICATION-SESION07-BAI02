package com.example.bai02.service;


import com.example.bai02.model.entity.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    public List<Category> findAll() {
        List<Category> list = new ArrayList<>();

        list.add(new Category(1, "Món chính"));
        list.add(new Category(2, "Đồ uống"));
        list.add(new Category(3, "Tráng miệng"));
        list.add(new Category(4, "Topping"));

        return list;
    }
}