package com.restaurant.bai2.service;

import org.springframework.stereotype.Service;

@Service
public class MenuService {
    public String getMenuByCategory(String category) {
        return "Thuc don loai: " + category;
    }
}
