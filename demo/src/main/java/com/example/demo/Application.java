package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@SpringBootApplication
public class Application {

	public Application(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	private  final  JdbcTemplate jdbcTemplate;

	@GetMapping("/hello")
	public void hello() {
		System.out.println("hello");
	}

	@GetMapping("/hello/{name}")
	public void helloName(@PathVariable String name) {
		System.out.printf("Hello%s!%n");
	}

	@GetMapping("/sum/{a}/{b}")
	public int sum(@PathVariable int a, @PathVariable int b) {
		return a+b;
	}

	@PostMapping("/echo")
	public void echo(@RequestBody String echo) {
		System.out.println(echo);
	}

	@PostMapping("/user/{firstname}/{lastname}")
	public void addUser(@PathVariable String firstname,@PathVariable String lastname) {
		jdbcTemplate.update("INSERT INTO users(firstname, lastname) VALUES(?, ?);", firstname, lastname);
	}
}
