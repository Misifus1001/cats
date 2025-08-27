package com.example.demo.cats.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.cats.models.CatDto;

@Service
public class CatsService {

    private List<CatDto> fillListCatDto(){

        List<CatDto> catDtoList = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            CatDto catDto = new CatDto(
                i, 
                "Cat" + i, 
                "Color"+i);

            catDtoList.add(catDto);
        }

        return catDtoList;
    } 


    public List<CatDto> getAllCats(){
        return fillListCatDto();
    }
    
}
