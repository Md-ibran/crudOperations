package com.crudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudoperations.entity.Pant;

public interface PantRepository extends JpaRepository<Pant, Long> {

}
