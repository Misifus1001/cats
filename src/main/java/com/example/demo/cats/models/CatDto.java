package com.example.demo.cats.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CatDto {

    private Integer id;
    private String name;
    private String color;
    
}