package org.example.grepecclient.controller;

import lombok.RequiredArgsConstructor;
import org.example.HelloReply;
import org.example.HelloRequest;
import org.example.SimpleGrpc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Iterator;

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
		Iterator<HelloReply> it = service.streamHello(HelloRequest.newBuilder().setName("name").build());
		int i = 0;
		StringBuilder sb = new StringBuilder();
		while(it.hasNext()){
			HelloReply next = it.next();
			System.out.println("next.getMessage() " + ++i + ": " + next.getMessage());
			sb.append(next.getMessage()).append('\n');
		}
		return sb.toString();
	}
}
