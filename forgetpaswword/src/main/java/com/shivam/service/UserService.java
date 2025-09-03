package com.shivam.service;

import java.security.SecureRandom;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.shivam.Repository.OtpRepository;
import com.shivam.Repository.UserRepository;
import com.shivam.entity.InvalidCredentialsException;
import com.shivam.entity.OtpRequest;
import com.shivam.entity.User;

@Service
public class UserService implements IUser {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OtpRepository otpRepository;
    @Autowired
    private JavaMailSender mailSender;
 

    public User register(User user) {

       
    	return userRepository.save(user);
    }

    public boolean login(String email, String password) {
    	User user=userRepository.findByEmail(email);
    		if (user == null || !user.getPassword().equals(password)) {
    	        throw new InvalidCredentialsException("Invalid username or password!");
    	        }

    	return true;

    	}

    public boolean resetPassword(String email, String newPassword) {
        User user = userRepository.findByEmail(email);
        if (user != null) {
            user.setPassword(newPassword);
            userRepository.save(user);
            return true;
        }
        return false;
    }
    public String generateAndSaveOtp(String email) {
        String otp = String.valueOf(new SecureRandom().nextInt(900000) + 100000);
        OtpRequest otpRequest = new OtpRequest();  // Create OtpRequest object
       System.out.println(email);
        otpRequest.setEmail(email);
        otpRequest.setOtp(otp);
        otpRepository.save(otpRequest);  // Save OTP to database
        return otp;
    }
    public void sendOtpEmail(String email, String otp) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setSubject("Password Reset OTP");
            message.setText("Your OTP for password reset is: " + otp);


            mailSender.send(message);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public boolean verifyOtp(String email,String otp) {
        Optional<OtpRequest> otpRequest = otpRepository.findByEmailAndOtp(email,otp);

        if (otpRequest.isPresent()) {
        	OtpRequest otpEntity = otpRequest.get();
            System.out.println(otpEntity.getEmail()+"=="+email);
            System.out.println(otpEntity.getOtp()+"=="+otp);



            if (otpEntity.getEmail().equals(email)&&otpEntity.getOtp().equals(otp)) {


            	return true;
            }
            }
        else {
		return false;
        }
		return false;
    }

    public boolean resetPassword1(String email, String newPassword) {
        // find the user
    	 User user = userRepository.findByEmail(email);
    	    if (user != null) {
    	      
    	        userRepository.save(user);
    	        return true;
    	    }
    	    return false;
    }

public User updateUser(int id,User user) {
Optional<User>us=userRepository.findById(id);
if(us.isPresent()) {
   User user1=us.get();
   user1.setEmail(user.getEmail());
   user1.setPassword(user.getPassword());
   user1.setUsername(user.getUsername());

   return  userRepository.save(user1) ;

}
   return null;

  }
public List<User> getAllUser(){

	return userRepository.findAll();

}
public void deleteUser(int id) {
    userRepository.deleteById(id);
}
}




