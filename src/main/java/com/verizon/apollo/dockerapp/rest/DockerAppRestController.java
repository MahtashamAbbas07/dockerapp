package com.verizon.apollo.dockerapp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dockerapp")
public class DockerAppRestController {

	@GetMapping("/message")
	public String getMessage() {
		return "Hello World";
	}

}
