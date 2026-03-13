package com.example.ecommerce.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProductResponse {

        private Long id;
        private String name;
        private String description;
        private double price;
        private int stock;
        private String category;

    }

