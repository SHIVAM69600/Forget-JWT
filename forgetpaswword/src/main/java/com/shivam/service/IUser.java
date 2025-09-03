package com.shivam.service;

import java.util.List;

import com.shivam.entity.User;

public interface IUser {
	  User register(User user);
	    boolean login(String email, String password);
	    boolean resetPassword(String email, String newPassword);
	    String generateAndSaveOtp(String email);
	    void sendOtpEmail(String email, String otp);
	    boolean verifyOtp(String email, String otp);
	    boolean resetPassword1(String email, String newPassword);
	    User updateUser(int id, User user);
	    List<User> getAllUser();
	    void deleteUser(int id);
}
