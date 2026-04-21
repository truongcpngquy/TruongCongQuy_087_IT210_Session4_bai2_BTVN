package com.restaurant.bai2.controller;

import com.restaurant.bai2.service.MenuService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MenuController {

    private final MenuService menuService;


    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/bai2/menu")
    @ResponseBody
    public String getMenu(
            @RequestParam(value = "category" , required = false, defaultValue = "chay") String category
    ) {


        return menuService.getMenuByCategory(category);
    }
}


// message Required parameter 'category' is not present. (Lỗi 400 khi khách hàng không cung cấp đủ thông tin)