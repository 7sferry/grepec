package org.example.grepecclient.controller;

import lombok.RequiredArgsConstructor;
import org.example.HelloReply;
import org.example.HelloRequest;
import org.example.SimpleGrpc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/************************
 * Made by [MR Ferry™]  *
 * on Desember 2025     *
 ************************/

@RestController
@RequiredArgsConstructor
public class HelloController{
	private final SimpleGrpc.SimpleBlockingStub service;

	@GetMapping("/grepec")
	public String hello(){
		HelloReply name = service.sayHello(HelloRequest.newBuilder().setName("name").build());
		return name.getMessage();
	}
}
