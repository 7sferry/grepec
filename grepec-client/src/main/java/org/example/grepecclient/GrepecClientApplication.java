package org.example.grepecclient;

import org.example.SimpleGrpc;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.grpc.client.GrpcChannelFactory;

@SpringBootApplication
public class GrepecClientApplication{

	static void main(String[] args){
		SpringApplication.run(GrepecClientApplication.class, args);
	}

	@Bean
	@Primary
	SimpleGrpc.SimpleBlockingStub stub(GrpcChannelFactory channels) {
		return SimpleGrpc.newBlockingStub(channels.createChannel("local"));
	}
}
