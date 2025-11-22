package com.crudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudoperations.entity.Bus;

public interface BusRepository extends JpaRepository<Bus, Long> {

}
