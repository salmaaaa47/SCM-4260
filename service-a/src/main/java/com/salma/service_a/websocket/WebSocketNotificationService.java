package com.salma.service_a.websocket;


import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;


@Service
public class WebSocketNotificationService {


    private final SimpMessagingTemplate messagingTemplate;


    public WebSocketNotificationService(
            SimpMessagingTemplate messagingTemplate) {

        this.messagingTemplate = messagingTemplate;
    }


    public void sendTransactionEvent(TransactionEvent event) {


        messagingTemplate.convertAndSend(
                "/topic/resources/" + event.getResourceId(),
                event
        );

    }
}