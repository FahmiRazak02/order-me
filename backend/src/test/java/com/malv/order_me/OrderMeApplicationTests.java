package com.malv.order_me;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class OrderMeApplicationTests {

	@Test
	void contextLoads() {
	}

}
