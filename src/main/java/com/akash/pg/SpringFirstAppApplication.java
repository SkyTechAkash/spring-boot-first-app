package com.akash.pg;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.akash.pg.dao.User;
import com.akash.pg.repository.UserRepository;

@SpringBootApplication
public class SpringFirstAppApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(SpringFirstAppApplication.class, args);
//		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
//		String[] beanDefinitionNames = run.getBeanDefinitionNames();
//		//for(String beans:beanDefinitionNames) {
//			for(int i =1; i<beanDefinitionNames.length;i++) {
//				System.out.println(i+". " + beanDefinitionNames[i]);
//			}
//		//}
//		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
//		System.out.println("Hello Akash!");
		UserRepository bean = run.getBean(UserRepository.class);

		//findByUserFirstName
//		List<User> byUserFirstName = bean.findByUserFirstName("Karishma");
//		for (User user : byUserFirstName) {
//			System.out.println("User By First Name: " + user);
//		}
		
//		List<User> byUserAgeLessThan = bean.findByUserAgeLessThan(25);
//		byUserAgeLessThan.forEach(s -> System.out.println(s));
		
//		List<User> byUserFirstNameStarting = bean.findByUserFirstNameStartingWith("A");
//		byUserFirstNameStarting.forEach(n -> System.out.println(n));
		
		List<User> byUserAddressContaining = bean.findByUserAddressContaining("Mangalore");
		for(User user : byUserAddressContaining) {
			System.out.println(user);
		}
		
		System.out.println("_________________________________________________");
		
		
		bean.getAllUser().forEach(u -> System.out.println(u));
		
		
		System.out.println("SpringFirstAppApplication.main()");
		
		User user = bean.getUser("Sachin");
		System.out.println(user);
		
	}

}
