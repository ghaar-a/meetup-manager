package br.com.tr.meetup_manager;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class MeetupManagerApplicationTests {

	@Test
	void contextLoads() {
	}

}
