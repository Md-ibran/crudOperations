package com.crudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudoperations.entity.Shirt;

public interface ShirtRepository extends JpaRepository<Shirt, Long> {

}
