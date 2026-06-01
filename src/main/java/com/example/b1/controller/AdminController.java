package com.example.b1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/admin/orders")
    public String getOrders() {
        return "Danh sách tất cả đơn hàng (CHỈ DÀNH CHO ADMIN)";
    }

    @GetMapping("/public/products")
    public String getPublicProducts() {
        return "Danh sách sản phẩm công khai";
    }

    @GetMapping("/")
    public String home() {
        return "Chào mừng đến với Trang chủ SmartRetail Hub";
    }

    @GetMapping("/user/profile")
    public String userProfile() {
        return "Trang thông tin cá nhân của User";
    }
}