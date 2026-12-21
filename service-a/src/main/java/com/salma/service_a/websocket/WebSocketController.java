package com.salma.service_a.websocket;


import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;


@Controller
public class WebSocketController {


    private final SimpMessagingTemplate messagingTemplate;


    public WebSocketController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }



    @MessageMapping("/subscribe")
    public void subscribe(String resourceId) {


        if(resourceId == null || resourceId.isEmpty()) {


            messagingTemplate.convertAndSend(
                    "/topic/resources/error",
                    new WebSocketMessage(
                            null,
                            "ERROR",
                            "Resource ID is required"
                    )
            );


            return;
        }



        messagingTemplate.convertAndSend(
                "/topic/resources/" + resourceId,
                new WebSocketMessage(
                        resourceId,
                        "SUBSCRIBED",
                        "Subscription successful"
                )
        );

    }

}