package com.salma.service_a.grpc;

import com.salma.grpc.*;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

@Service
public class ResourceGrpcClient {

    @GrpcClient("resource-service")
    private ResourceServiceGrpc.ResourceServiceBlockingStub blockingStub;


    public ReservationResponse reserveCapacity(
            String resourceId,
            int seats) {

        ReservationRequest request =
                ReservationRequest.newBuilder()
                        .setResourceId(resourceId)
                        .setSeats(seats)
                        .build();

        return blockingStub.reserveCapacity(request);
    }


    public AvailabilityResponse checkAvailability(String resourceId) {

        AvailabilityRequest request =
                AvailabilityRequest.newBuilder()
                        .setResourceId(resourceId)
                        .build();

        return blockingStub.checkAvailability(request);
    }
}