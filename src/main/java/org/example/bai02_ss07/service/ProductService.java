package org.example.bai02_ss07.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    public void addProduct(String productName) {
        System.out.println("Dang them san pham: " + productName);
        System.out.println("Luu thanh cong");
    }
}