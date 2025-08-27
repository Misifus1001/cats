package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.models.CatDto;

@Service
public class CatsService {

    List<CatDto> catDtoList = new ArrayList<>();

    private void validarLista(){
        if (catDtoList.isEmpty()) {
            catDtoList = fillListCatDto();
            
        }
    }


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
        validarLista();
        return catDtoList;
    }

    public CatDto getCatDtoById(Integer id){
        CatDto catDtoFind = new CatDto();

        for (CatDto catDto : catDtoList) {
            if (catDto.getId() == id) {
                catDtoFind = catDto;
                break;
            }
            
        }
        return catDtoFind;

    }

    public CatDto saveCatDto(CatDto catDto){
        validarLista();
        catDto.setId(catDtoList.size() + 1);
        catDtoList.add(catDto);
        return catDto;
    }


    public CatDto editCatDto(Integer id, CatDto catDtoEdit){
    
        validarLista();

        CatDto catDto = new CatDto();

        for (int i = 0; i < catDtoList.size(); i++) {

            if (id == catDtoList.get(i).getId()) {
                catDtoList.get(i).setColor(catDtoEdit.getColor());
                catDtoList.get(i).setName(catDtoEdit.getName());
                catDto = catDtoList.get(i);
                break;
                
            }
            
        }
        return catDto;
    }

    
    public String deleteCatDtoById(Integer id){
        
        validarLista();
    
        CatDto catDtoFind = getCatDtoById(id);
     
        for (CatDto catDto : catDtoList) {
            if (catDto.getId() == catDtoFind.getId()) {
                catDtoList.remove(catDto);
                break;
            }
            
        }
        return "Gato borrado";
    }
    
}
