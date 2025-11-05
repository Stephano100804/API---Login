package com.mecorp.MedatCorp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MedatCorpApplication {
	
	 static {
        System.setProperty("java.library.path", "C:\\MedatCorp\\auth");
    }

	public static void main(String[] args) {
		SpringApplication.run(MedatCorpApplication.class, args);
	}

}
