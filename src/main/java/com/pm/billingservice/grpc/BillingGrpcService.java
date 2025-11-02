package com.pm.billingservice.grpc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import billing.BillingResponse;
import billing.BillingServiceGrpc.BillingServiceImplBase;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class BillingGrpcService extends BillingServiceImplBase {
	private static final Logger log = LoggerFactory.getLogger(BillingGrpcService.class);

	@Override
	public void createBillingAccount(billing.BillingRequest billingRequest,
			StreamObserver<BillingResponse> responseObserver) {
		log.info("create billing account request received {}", billingRequest.toString());

		// Bussiness logic ex : save to database ,perform calculations
		BillingResponse response = BillingResponse.newBuilder().setAccountId("12345").setStatus("ACTIVE").build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
		
	}
}
