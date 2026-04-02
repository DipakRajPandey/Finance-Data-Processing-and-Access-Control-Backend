package com.finance.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.finance.entity.Role;
import com.finance.entity.Users;
import com.finance.exception.DuplicateResourceException;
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
		return userRepo.save(user) ;
	}
	
	

}
