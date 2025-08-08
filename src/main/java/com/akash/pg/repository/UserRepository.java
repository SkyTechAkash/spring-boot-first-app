package com.akash.pg.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.akash.pg.dao.User;

public interface UserRepository extends CrudRepository<User, Integer> {
	
	//Derived Query Method
	public List<User> findByUserFirstName(String userFirstName);
	
	public List<User> findByUserAgeLessThan(int userAge);
	
	public List<User> findByUserFirstNameStartingWith(String prefix);
	
	public List<User> findByUserAddressContaining(String city);
	
	
	//Native SQL Query
	@Query(value = "select * from user_data",nativeQuery = true)
	public List<User> getAllUser();
	
	//JPQL(Java Persistence Query Language)
	@Query("select u FROM User u WHERE userFirstName =:name")
	public User getUser(@Param("name") String name);
	
}
