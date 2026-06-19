package com.dockerdemo.dockerdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class dockerController {
	
	@GetMapping("/demo")
	public String demo() {
		
		return "hello docker";
	}

}
