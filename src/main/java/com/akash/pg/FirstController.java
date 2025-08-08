package com.akash.pg;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.akash.pg.dao.User;
import com.akash.pg.services.UserService;

@RestController
public class FirstController {
	
	@Autowired
	private UserService userService;

	@GetMapping("/hello")
	@ResponseBody
	public String helloWorld() {
		return "Hello Akash, From Today You have Started a Spring Boot After a long wait.. Great to hear this.. JAI SHREE RAM, SITA-RAM, JAI HANUMAN JI....";
	}
	
	@GetMapping("/home")
	public String home() {
		return "home";
	}
	
	//adding user Data into DB
	
	@PostMapping("/createUpdate")
	public String adding( @RequestBody User user ,Model model) {
		//User user = new User("Akash", "Tomar", 25, "Jagrati Vihar, Meerut, U.P [250004]");
		userService.createUser(user);
		//userService.updateUser(user);
		//model.addAttribute("user", user);
		return "userUpdated";
		
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		userService.deleteUser(id);
		return "userId: " + id + " has been deleted..";
		
	}

}
