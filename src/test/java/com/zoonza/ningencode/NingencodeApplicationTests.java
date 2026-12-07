package com.zoonza.ningencode;

import com.zoonza.ningencode.testcontainers.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class NingencodeApplicationTests {

	@Test
	void contextLoads() {
	}

}
