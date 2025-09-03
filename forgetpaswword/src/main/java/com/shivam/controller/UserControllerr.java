package com.shivam.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shivam.entity.ForgotPasswordRequest;
import com.shivam.entity.OtpRequest;
import com.shivam.entity.ResponseMessage;
import com.shivam.entity.User;
import com.shivam.model.JwtUtil;
import com.shivam.model.UserEmail;
import com.shivam.service.IUser;
import com.shivam.service.UserService;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/user")

public class UserControllerr {
	 @Autowired
	    private IUser  userService;
	@Autowired 
	    private JwtUtil jwtutil;
	    
	 
	    @PostMapping("/register")
	    public ResponseEntity<ResponseMessage> register(@RequestBody User user) {
            userService.register(user);
	        return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage("User registered successfully!"));
	      //  return ResponseEntity.status(HttpStatus.ACCEPTED).body("User registered successfully!");
	      // return ResponseEntity.ok("User registered successfully!");
	    }


	    @PostMapping("/login")
	    public ResponseEntity<Map<String, String>> login(@RequestBody User user) {
	        Map<String, String> response = new HashMap<>();
	        boolean loging = userService.login(user.getEmail(), user.getPassword());

	        if (loging) {
	            
	            String token = jwtutil.generateToken(user.getEmail());

	            response.put("message", "success");
	            response.put("token", token); // ✅ टोकन को response में भेजें

	            return ResponseEntity.ok(response);
	        } else {
	            response.put("message", "Invalid credentials");
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
	        }
	    }

//	      @PostMapping("/forgot-password")
//	    public ResponseEntity<String> forgotPassword(@RequestBody ForgotPasswordRequest request) {
//	        boolean Reset = userService.resetPassword(request.getEmail(), request.getNewPassword());
//	        if (Reset) {
//	            return ResponseEntity.ok("Password reset successful!");
//	        } else {
//	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User with this email does not exist!");
//	        }
//	    }
//
	    @PostMapping("/forgot")
	    public ResponseEntity<Map<String, String>> forgotPassword(@RequestBody UserEmail userEmail) {
	        String otp = userService.generateAndSaveOtp(userEmail.getEmail());
	        userService.sendOtpEmail(userEmail.getEmail(), otp);
   // response ko jeson form mei send kar rahe na ki string mei
	        Map<String, String> response = new HashMap<>();
	        response.put("message", "send otp");

	        return ResponseEntity.ok(response);
	    }

	    @PostMapping("/verify-otp")
	    public ResponseEntity<Map<String , String>> verifyOtp(@RequestBody OtpRequest otpRequest) {
	    	Map<String, String> response = new HashMap<>();
	    	boolean isValid = userService.verifyOtp(otpRequest.getEmail(), otpRequest.getOtp());
	        if (isValid) {
	        	response.put("message", "create new password");
	            return ResponseEntity.ok(response);
	        } else {
	            response.put("message", "Invalid OTP");
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
	        }
	    }
	    @PostMapping("/passwordChange")
	    public ResponseEntity<Map<String, String>> resetPassword(@RequestBody ForgotPasswordRequest request ){
	    	Map<String, String> respons=new HashMap<>();
	            boolean isReset = userService.resetPassword1(request.getEmail(),request.getNewPassword());
	    	if (isReset) {
	    		respons.put("message", "Password reset successfully");
                return ResponseEntity.ok(respons);
            }
         else {
	    		respons.put("message","can not change");

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respons);
    }
	    }
@PutMapping("/update/{id}")
public ResponseEntity<ResponseMessage> updateUser(@PathVariable int id,@RequestBody User user){
	User user1=userService.updateUser(id,user);
    return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage("User registered successfully!"));
}

@GetMapping("/getAll")
public List<User> getAllUSer(){
List<User> users=userService.getAllUser();
	return users;

}
@DeleteMapping("/delete/{id}")
public void deleteUser(@PathVariable int id) {
    userService.deleteUser(id);
}
}
