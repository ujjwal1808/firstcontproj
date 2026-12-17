package com.app.cls;

import java.util.Arrays;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class BRController {
	
	private BookRepository bkRepo;
	private RetValsRepository rvRepo;
	
	public BRController(BookRepository b, RetValsRepository rv) {
		this.bkRepo = b;
		this.rvRepo = rv;
	}
	
	@GetMapping("/sendval")
	public RetVals insVals() {
		int id = 20;
		int ida = 1;
		RetVals r = new RetVals();
		Book b = bkRepo.findById(id).get();
		RetVals rv = rvRepo.findById(ida).get();
		
		String aa = b.toString();
		rv.setValsent(aa);
		rv.setSname("ServiceOne");
		rvRepo.save(rv);
		r=rv;
		return r;
	}
	


}
