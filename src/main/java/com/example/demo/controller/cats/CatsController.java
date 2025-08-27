package com.example.demo.controller.cats;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.CatDto;
import com.example.demo.service.CatsService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/cats")
public class CatsController {
    
    @Autowired
    private CatsService catsService;

    @GetMapping
    public List<CatDto> getCatDtos() {
        return catsService.getAllCats();
    }

    @GetMapping("/{id}")
    public CatDto getCatDtoById(@PathVariable("id") Integer Id) {
        return catsService.getCatDtoById(Id);
    }

    @PostMapping
    public CatDto saveCatDto(@RequestBody CatDto catDto) {
        return catsService.saveCatDto(catDto);
    }

    @PutMapping("/{id}")
    public CatDto editCatDto(@PathVariable("id") Integer id, @RequestBody CatDto catDto) {
        
        return catsService.editCatDto(id, catDto);
    }

    @DeleteMapping("/{id}")
    public String deleteCatDtoById(@PathVariable("id") Integer id) {
        
        return catsService.deleteCatDtoById(id);
    }

}