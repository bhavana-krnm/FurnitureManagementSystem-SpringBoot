package com.example.Task9.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.Task9.Model.Furniture;
import com.example.Task9.Repository.FurnitureRepository;

@Component 
public class FurnitureDAO {
    
    private final FurnitureRepository repository;

    public FurnitureDAO(FurnitureRepository repository){
        this.repository=repository;
    }

    public Furniture saveFurniture(Furniture furnitures){
        return repository.save(furnitures);
    }

    public List<Furniture> getAllFurniture(){
        return repository.findAll();
    }

    public Furniture getFurnitureById(long furnitureId){
        return repository.findById(furnitureId).orElseThrow();
    }

    public Furniture updateFurniture(long furnitureId, Furniture furnitures){
        Furniture oldData=repository.findById(furnitureId).orElseThrow();
        oldData.setFurnitureName(furnitures.getFurnitureName());
        oldData.setFurnitureCategory(furnitures.getFurnitureCategory());
        oldData.setMaterial(furnitures.getMaterial());
        oldData.setBrand(furnitures.getBrand());
        oldData.setPrice(furnitures.getPrice());
        oldData.setStockQuantity(furnitures.getStockQuantity());
        oldData.setWarrantyYears(furnitures.getWarrantyYears());

        return repository.save(oldData);
    }

    public void deleteFurnitures(long furnitureId){
        repository.deleteById(furnitureId);
    }

}

