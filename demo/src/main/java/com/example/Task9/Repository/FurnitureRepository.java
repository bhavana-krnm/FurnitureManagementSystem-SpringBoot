package com.example.Task9.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Task9.Model.Furniture;

public interface FurnitureRepository extends JpaRepository<Furniture, Long> {
    
}
