package com.malv.order_me;

import org.springframework.boot.SpringApplication;

public class TestOrderMeApplication {

	public static void main(String[] args) {
		SpringApplication.from(OrderMeApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
