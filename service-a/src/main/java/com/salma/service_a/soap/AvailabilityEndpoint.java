package com.salma.service_a.soap;

import com.salma.grpc.AvailabilityResponse;
import com.salma.service_a.grpc.ResourceGrpcClient;
import com.salma.service_a.soap.generated.GetAvailabilityRequest;
import com.salma.service_a.soap.generated.GetAvailabilityResponse;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;


@Endpoint
public class AvailabilityEndpoint {


    private static final String NAMESPACE =
            "http://salma.com/availability";


    private final ResourceGrpcClient resourceGrpcClient;


    public AvailabilityEndpoint(ResourceGrpcClient resourceGrpcClient) {
        this.resourceGrpcClient = resourceGrpcClient;
    }



    @PayloadRoot(
            namespace = NAMESPACE,
            localPart = "getAvailabilityRequest"
    )
    @ResponsePayload
    public GetAvailabilityResponse getAvailability(
            @RequestPayload GetAvailabilityRequest request) {


       AvailabilityResponse grpcResponse;

try {

    grpcResponse =
            resourceGrpcClient.checkAvailability(
                    request.getResourceId()
            );

} catch (Exception ex) {

    System.out.println("SOAP ERROR: " + ex.getMessage());

    throw ex;
}


        GetAvailabilityResponse response =
                new GetAvailabilityResponse();

        response.setResourceId(
                grpcResponse.getResourceId()
        );

        response.setAvailableCapacity(
                grpcResponse.getAvailableCapacity()
        );


        return response;
    }
}