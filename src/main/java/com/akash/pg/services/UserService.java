package com.akash.pg.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.akash.pg.dao.User;
import com.akash.pg.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Transactional
	public void  createUser(User user) {
		User save = userRepository.save(user);
	    System.out.println("Saved User: " + save);
	}
	
	@Transactional
	public void updateUser(User user) {
		User user2 = userRepository.findById(2).get();
		user2.setUserFirstName("Karishma");
	}
	
	public void deleteUser(int id) {
		userRepository.deleteById(id);
	}

}
