package com.springBoot.prashant;

import com.springBoot.prashant.Dao.UserRepository;
import com.springBoot.prashant.entity.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class SpringBootProjectApplication {

	public static void main(String[] args) {

	 ApplicationContext context= SpringApplication.run(SpringBootProjectApplication.class, args);

		UserRepository userRepository = context.getBean(UserRepository.class);



// //    Create
//		User user = new User();
//        user.setName("My name is prashant");
//		user.setCity("Agra");
//		user.setStatus("Success");
//
// //Saving Single User
//	 User user3= userRepository.save(user);
//		System.out.println(user3);
//
//		User user1=new User();
//		user1.setName("veer hanuman");
//		user1.setCity("universe");
//		user1.setStatus(" bhakt ");
//
//		User user2=new User();
//		user2.setName("Shree ram");
//		user2.setCity("ayodhya nagri");
//		user2.setStatus(" Prabhu  ");
//
//
// // for multiple line use list and pass that list in saveAll function
//		Iterable<User> result =userRepository.saveAll(List.of(user1,user2));
//		result.forEach(System.out::println);


//		// ** Update   user by id
//		Optional<User> Option = userRepository.findById(2);
//		User user=Option.get();
//		user.setName("nimish");
//		user.setStatus(" java ");
//		userRepository.save(user);
//		System.out.println(user);


		// *** GET Value
		// use findById method -> for get data by ID
		// use findAll method -> for get all data
//Use findAllById ->> so you can got all rows by multiple IDs
//		Iterable<User> itr=userRepository.findAllById(List.of(1,2));
//
//		Iterable<User> itr = userRepository.findAll();
//		// for each loop
//		itr.forEach(System.out::println);


		// ** Deleting       element By userRepository in database.

//		userRepository.deleteById(1);

//		System.out.println(" Deleted Successfully ");
//		Iterable<User> ite = userRepository.findAll();
//		ite.forEach(System.out::println);



		// for custom finder method / Derived Query Method you need to go first on UserRepository class and make Custom finder method

//		List<User> lst =userRepository.findByName("ram");

//		List<User> lst=userRepository.findByNameAndCity("ram","ayodhya");

//		List<User> lst=userRepository.findByIdLessThan(7);

//		lst.forEach(System.out::println);

//		List<User> lst= userRepository.selectByUser("ram");

//		List<User> lst=userRepository.selectByUserAndCity("Shree ram","ayodhya nagri");
//		lst.forEach(System.out::println);







    }

}
