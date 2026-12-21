package com.salma.service_b.grpc;

import com.salma.grpc.*;
import com.salma.service_b.model.Resource;
import com.salma.service_b.service.ResourceService;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;


@GrpcService
public class ResourceGrpcService extends ResourceServiceGrpc.ResourceServiceImplBase {


    private final ResourceService resourceService;


    public ResourceGrpcService(ResourceService resourceService) {
        this.resourceService = resourceService;
    }


    @Override
    public void checkAvailability(
            AvailabilityRequest request,
            StreamObserver<AvailabilityResponse> responseObserver) {


        Resource resource =
                resourceService.getResourceById(request.getResourceId());


        if (resource == null) {

            responseObserver.onError(
                    new RuntimeException("Resource not found")
            );

            return;
        }


        AvailabilityResponse response =
                AvailabilityResponse.newBuilder()
                        .setResourceId(resource.getResourceId())
                        .setAvailableCapacity(resource.getAvailableCapacity())
                        .build();


        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
    @Override
public void reserveCapacity(
        ReservationRequest request,
        StreamObserver<ReservationResponse> responseObserver) {

    Resource resource =
            resourceService.reserveCapacity(
                    request.getResourceId(),
                    request.getSeats()
            );

    if (resource == null) {

        ReservationResponse response =
                ReservationResponse.newBuilder()
                        .setSuccess(false)
                        .setMessage("Reservation rejected")
                        .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
        return;
    }


    ReservationResponse response =
            ReservationResponse.newBuilder()
                    .setSuccess(true)
                    .setMessage("Capacity reserved successfully")
                    .setAvailableCapacity(resource.getAvailableCapacity())
                    .build();


    responseObserver.onNext(response);
    responseObserver.onCompleted();
}



@Override
public void releaseCapacity(
        ReservationRequest request,
        StreamObserver<ReservationResponse> responseObserver) {


    Resource resource =
            resourceService.releaseCapacity(
                    request.getResourceId(),
                    request.getSeats()
            );


    if (resource == null) {

        ReservationResponse response =
                ReservationResponse.newBuilder()
                        .setSuccess(false)
                        .setMessage("Release rejected")
                        .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
        return;
    }


    ReservationResponse response =
            ReservationResponse.newBuilder()
                    .setSuccess(true)
                    .setMessage("Capacity released successfully")
                    .setAvailableCapacity(resource.getAvailableCapacity())
                    .build();


    responseObserver.onNext(response);
    responseObserver.onCompleted();
}



@Override
public void adjustCapacity(
        AdjustmentRequest request,
        StreamObserver<ReservationResponse> responseObserver) {


    Resource resource =
            resourceService.adjustCapacity(
                    request.getResourceId(),
                    request.getAmount()
            );


    if (resource == null) {

        ReservationResponse response =
                ReservationResponse.newBuilder()
                        .setSuccess(false)
                        .setMessage("Adjustment rejected")
                        .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
        return;
    }


    ReservationResponse response =
            ReservationResponse.newBuilder()
                    .setSuccess(true)
                    .setMessage("Capacity adjusted successfully")
                    .setAvailableCapacity(resource.getAvailableCapacity())
                    .build();


    responseObserver.onNext(response);
    responseObserver.onCompleted();
}
}