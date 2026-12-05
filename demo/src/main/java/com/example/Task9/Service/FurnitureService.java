package com.example.Task9.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Task9.DAO.FurnitureDAO;
import com.example.Task9.Model.Furniture;

@Service 
public class FurnitureService {
    
    private final FurnitureDAO dao;

    public FurnitureService(FurnitureDAO dao){
        this.dao=dao;
    }

    public Furniture addFurn(Furniture furnitures){
        return dao.saveFurniture(furnitures);
    }

    public List<Furniture> getAllFurn(){
        return dao.getAllFurniture();
    }

    public Furniture getFurnById(long furnitureId){
        return dao.getFurnitureById(furnitureId);
    }

    public Furniture updateFurn(long furnitureId, Furniture furnitures){
        return dao.updateFurniture(furnitureId, furnitures);
    }

    public void deleteFurn(long furnitureId){
        dao.deleteFurnitures(furnitureId);
    }
}

