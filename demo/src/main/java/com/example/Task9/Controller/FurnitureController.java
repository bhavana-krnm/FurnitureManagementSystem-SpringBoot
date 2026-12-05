package com.example.Task9.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task9.Model.Furniture;
import com.example.Task9.Service.FurnitureService;

@CrossOrigin (origins = "*")
@RestController 
@RequestMapping ("/api")
public class FurnitureController {
     private final FurnitureService service;

    public FurnitureController(FurnitureService service){
        this.service=service;
    }

    @PostMapping("/furniture")
    public Furniture addFurniture(@RequestBody Furniture furnitures) {
        return service.addFurn(furnitures);
    }

    @GetMapping("/furniture")
    public List<Furniture> getAllFurniture() {
        return service.getAllFurn();
    }

    @GetMapping("/furniture/{furnitureId}")
    public Furniture getFurnitureById(@PathVariable long furnitureId) {
        return service.getFurnById(furnitureId);
    }

    @PutMapping("furniture/{furnitureId}")
    public Furniture updateFurniture(@PathVariable long furnitureId, @RequestBody Furniture furnitures) {
        return service.updateFurn(furnitureId, furnitures);
    }
    
    @DeleteMapping("/furniture/{furnitureId}")
    public String deleteFurnitureById(@PathVariable long furnitureId){
        try{
            service.deleteFurn(furnitureId);
            return "Deleted Successfully !";
        }
        catch(Exception e){
            return "Error !";
        }
    }

}
