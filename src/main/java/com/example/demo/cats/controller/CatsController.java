package com.example.demo.cats.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.cats.models.CatDto;
import com.example.demo.cats.service.CatsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/cats")
public class CatsController {
    
    @Autowired
    private CatsService catsService;

    @GetMapping
    public List<CatDto> getAllCats() {
        return catsService.getAllCats();
    }

}
