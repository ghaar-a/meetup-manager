package br.com.tr.meetup_manager;

import org.springframework.boot.SpringApplication;

public class TestMeetupManagerApplication {

	public static void main(String[] args) {
		SpringApplication.from(MeetupManagerApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
