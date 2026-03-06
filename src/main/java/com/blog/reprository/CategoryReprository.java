package com.blog.reprository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.entity.Category;

public interface CategoryReprository extends JpaRepository<Category, Integer> {

}
