package com.crudoperations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudoperations.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

}
