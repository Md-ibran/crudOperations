package com.crudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudoperations.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Long> {

}
