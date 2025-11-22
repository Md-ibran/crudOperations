package com.crudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudoperations.entity.Stop;

public interface StopRepository extends JpaRepository<Stop, Long> {

}
