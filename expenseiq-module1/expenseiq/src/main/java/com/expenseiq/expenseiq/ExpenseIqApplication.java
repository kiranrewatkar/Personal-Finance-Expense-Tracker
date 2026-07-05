package com.expenseiq.expenseiq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the ExpenseIQ application.
 *
 * <p>ExpenseIQ is an enterprise-grade expense tracking system built with
 * Spring Boot, Spring Security (JWT), Spring Data JPA, and MySQL. It exposes
 * REST APIs for authentication, expense/income/budget management, reporting,
 * analytics, and administration.</p>
 *
 * <p>{@code @SpringBootApplication} is a convenience annotation that combines:</p>
 * <ul>
 *   <li>{@code @Configuration} - marks this class as a source of bean definitions</li>
 *   <li>{@code @EnableAutoConfiguration} - tells Spring Boot to auto-configure beans
 *       based on the dependencies on the classpath (e.g., configures a DataSource
 *       because spring-boot-starter-data-jpa + mysql-connector-j are present)</li>
 *   <li>{@code @ComponentScan} - scans the current package and sub-packages for
 *       Spring-managed components ({@code @Component}, {@code @Service},
 *       {@code @Repository}, {@code @Controller}, etc.)</li>
 * </ul>
 */
@SpringBootApplication
public class ExpenseIqApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExpenseIqApplication.class, args);
    }

}
