package org.example.b2.service;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    public void add(String name){
        System.out.println("Adding "+name);
    }
}
