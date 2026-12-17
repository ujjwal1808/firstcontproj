package com.app.cls;



import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.slf4j.LoggerFactory;


@SpringBootApplication
public class MicroservJpaProjSecondApplication implements CommandLineRunner{
	
	@Autowired
	private BookRepository bookRepo;
	

	private final static Logger logger = LoggerFactory.getLogger(MicroservJpaProjSecondApplication.class);
	public static void main(String[] args) {
		SpringApplication.run(MicroservJpaProjSecondApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Book b = bookRepo.findById(20).orElseThrow();
		logger.info(b.toString());
//		System.out.println(bookRepo.findAll());
		
	}

}
