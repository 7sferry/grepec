package org.example.grepecserver.grpc;

import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import org.example.HelloReply;
import org.example.HelloRequest;
import org.example.SimpleGrpc;
import org.springframework.grpc.server.service.GrpcService;

/************************
 * Made by [MR Ferry™]  *
 * on Desember 2025     *
 ************************/

@GrpcService
@Slf4j
public class HelloService extends SimpleGrpc.SimpleImplBase{

	@Override
	public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
		log.info("Hello {}", request.getName());
		if (request.getName().startsWith("error")) {
			throw new IllegalArgumentException("Bad name: " + request.getName());
		}
		if (request.getName().startsWith("internal")) {
			throw new RuntimeException();
		}
		HelloReply reply = HelloReply.newBuilder().setMessage("Hello ==> " + request.getName()).build();
		responseObserver.onNext(reply);
		responseObserver.onCompleted();
	}

	@Override
	public void streamHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
		log.info("Hello {}", request.getName());
		int count = 0;
		while (count < 10) {
			HelloReply reply = HelloReply.newBuilder().setMessage("Hello(" + count + ") ==> " + request.getName()).build();
			responseObserver.onNext(reply);
			count++;
			try {
				Thread.sleep(1000L);
			}
			catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				responseObserver.onError(e);
				return;
			}
		}
		responseObserver.onCompleted();
	}

}
