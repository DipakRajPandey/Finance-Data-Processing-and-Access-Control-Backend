package com.finance.service;

import java.util.ArrayList;
import java.util.List;

import com.finance.dto.UsersDTO;
import com.finance.entity.Users;

public interface UsersService {
public Users addUser(Users user);
public List<Users> getAllUsers();
public String deleteUser(String email);
public Users updateUser(String email, UsersDTO user);
}
