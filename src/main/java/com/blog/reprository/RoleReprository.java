package com.blog.reprository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blog.entity.Role;

public interface RoleReprository extends JpaRepository< Role, Integer> {

}
