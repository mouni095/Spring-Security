package com.example.SpringSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SpringSecurity.entity.Users;

public interface UserRepository extends JpaRepository<Users,Long>{
	//Derived Query
	Users findByEmail(String email);
		
}


