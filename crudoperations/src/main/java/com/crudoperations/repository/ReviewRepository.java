package com.crudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudoperations.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

}
