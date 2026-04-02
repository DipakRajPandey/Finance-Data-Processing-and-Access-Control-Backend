package com.finance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.entity.Users;
import com.finance.service.UsersService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UsersService userService;
	@GetMapping("/add")
	public ResponseEntity<String> user(@Valid @RequestBody Users user) {
		return new  ResponseEntity<> ("Hello Dipak",HttpStatus.CREATED);
	}
	
	@PostMapping("/add")
	public ResponseEntity<Users> addUser(@Valid @RequestBody Users user) {
		return new  ResponseEntity<> (userService.addUser(user),HttpStatus.CREATED);
	}
}
