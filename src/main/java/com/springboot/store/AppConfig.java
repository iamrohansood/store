package com.springboot.store;

import com.springboot.store.PaymentService;
import com.springboot.store.StripePaymentService;
import com.springboot.store.userregistrationexercise.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Value("${paymentGateway}")
    private String paymentGateway;

    @Bean
    public PaymentService stripe() {
        // if ...
        return new StripePaymentService();
    }

    @Bean
    public PaymentService paypal() {
        return new PayPalPaymentService();
    }

    @Bean
    public OrderService orderService() {
        if(paymentGateway.equals("stripe")) {
            return new OrderService(stripe());
        }
        else return new OrderService(paypal());
    }

    @Bean
    public NotificationService emailNotification() {
        return new EmailNotificationService();
    }

    @Bean
    public UserRepository userRepository() {
        return new InMemoryUserRepository();
    }

    @Bean
    public UserService userService() {
        return new UserService(userRepository(), emailNotification());
    }
}