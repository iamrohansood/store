package com.springboot.store;

import com.springboot.store.notificationexercise.NotificationManager;
import com.springboot.store.userregistrationexercise.User;
import com.springboot.store.userregistrationexercise.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(StoreApplication.class, args);
//		var orderService = context.getBean(OrderService.class);
//		var notificationManager = context.getBean(NotificationManager.class);
//		notificationManager.sendNotification("email", "Hi, nothing to see here!");
//		orderService.setPaymentService(new StripePaymentService());
//		orderService.placeOrder();

		var userService = context.getBean(UserService.class);
		userService.registerUser(new User("Rohan", "rohan@gmail.com", "Admin@123", 1234L));
//		userService.registerUser(new User("Sood", "rohan@gmail.com", "Admin@123", 1234L));
		context.close();
	}

}
