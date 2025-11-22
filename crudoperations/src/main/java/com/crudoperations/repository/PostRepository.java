package com.crudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudoperations.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long> {

}
