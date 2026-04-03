package com.finance.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.finance.dto.UsersDTO;
import com.finance.entity.Role;
import com.finance.entity.Users;
import com.finance.exception.DuplicateResourceException;
import com.finance.exception.ResourceNotFoundException;
import com.finance.repository.UsersRepository;
import com.finance.service.UsersService;
@Service
public class UsersServiceImpl implements UsersService{

	@Autowired
	private UsersRepository userRepo;
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	@Override
	public Users addUser(Users user) {
		// TODO Auto-generated method stub
		if(userRepo.findByEmail(user.getEmail()).isPresent()) {
			throw new DuplicateResourceException("Email id "+user.getEmail()+" already exist");
		}
	user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole(Role.USER);
		user.setActive(true);
//		Also use OTP for email validation  that is more useful later update operation
		return userRepo.save(user) ;
	}
	@Override
	public List<Users> getAllUsers() {
		// TODO Auto-generated method stub
		List<Users> allUsers=userRepo.findAll();
		if(allUsers.size()<1) {
			throw new ResourceNotFoundException("No any user present ");
		}
		return allUsers;
	}
	@Override
	public String deleteUser(String email) {
		// TODO Auto-generated method stub
		Users user=userRepo.findByEmail(email).orElse(null);
		if(user==null) {
			throw new ResourceNotFoundException("User of given email is "+email+ " does not exist");		
		}
		userRepo.delete(user);
		return "Users of email "+email+" deleted successfuly";
	}
	@Override
	public Users updateUser(String email, UsersDTO user) {
		// TODO Auto-generated method stub
		Users oldUser=userRepo.findByEmail(email).orElse(null);
		if(oldUser==null) {
			throw new ResourceNotFoundException("User of given email is "+email+ " does not exist");		
		}
		if(user.getName()!=null && !user.getName().isBlank() ) {
			oldUser.setName(user.getName());
		}
		if(user.getPassword()!=null && !user.getPassword().isBlank()) {
			oldUser.setPassword(passwordEncoder.encode(user.getPassword()));

		}
		if( user.getRole()!=null && user.getRole().equals("USER") ) {
			oldUser.setRole(Role.USER);
		}
		if(user.getRole()!=null && user.getRole().equals("ANALYTS") ){
			oldUser.setRole(Role.ANALYTS);
		}
	if(user.getRole()!=null && user.getRole().equals("ADMIN") ) {
		oldUser.setRole(Role.ADMIN);
	}
		if(user.getActive() !=null && user.getActive()== true) {
			oldUser.setActive(true);
	
		}
		if(user.getActive() !=null && user.getActive()== false) {
			oldUser.setActive(false);
	
		}
		
		;
		return userRepo.save(oldUser);
	}
	
	

}
