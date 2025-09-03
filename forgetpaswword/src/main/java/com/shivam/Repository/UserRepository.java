package com.shivam.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivam.entity.User;

public interface UserRepository extends JpaRepository<User,Integer>{
	 User findByEmail(String email);
}
