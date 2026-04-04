package com.finance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.dto.UsersDTO;
import com.finance.entity.Users;
import com.finance.service.UsersService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
@Tag(name="Users Apis")
@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UsersService userService;
	@GetMapping("/all")
	public ResponseEntity<List<Users>> user() {
		return new  ResponseEntity<> (userService.getAllUsers(),HttpStatus.FOUND);
	}
	
	@PostMapping("/add")
	public ResponseEntity<Users> addUser(@Valid @RequestBody Users user) {
		return new  ResponseEntity<> (userService.addUser(user),HttpStatus.CREATED);
	}
	@DeleteMapping("/delete/{email}")
	public ResponseEntity<String> deleteUser(@PathVariable("email") String email){
		return new  ResponseEntity<> (userService.deleteUser(email),HttpStatus.OK);

	}
	@PutMapping("/update/{email}")
	public ResponseEntity<Users> updateUser(@RequestBody UsersDTO user,@PathVariable("email") String email){
		return new  ResponseEntity<> (userService.updateUser(email,user),HttpStatus.OK);
	
	}
}
