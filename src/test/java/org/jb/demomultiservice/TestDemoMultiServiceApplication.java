package org.jb.demomultiservice;

import org.springframework.boot.SpringApplication;

public class TestDemoMultiServiceApplication {

	public static void main(String[] args) {
		SpringApplication.from(DemoMultiServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
