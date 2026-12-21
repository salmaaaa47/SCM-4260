package com.salma.service_a.websocket;


public class TransactionEvent {

    private String transactionId;
    private String resourceId;
    private String eventType;
    private int remainingCapacity;


    public TransactionEvent() {
    }


    public TransactionEvent(String transactionId,
                            String resourceId,
                            String eventType,
                            int remainingCapacity) {

        this.transactionId = transactionId;
        this.resourceId = resourceId;
        this.eventType = eventType;
        this.remainingCapacity = remainingCapacity;
    }


    public String getTransactionId() {
        return transactionId;
    }


    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }


    public String getResourceId() {
        return resourceId;
    }


    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }


    public String getEventType() {
        return eventType;
    }


    public void setEventType(String eventType) {
        this.eventType = eventType;
    }


    public int getRemainingCapacity() {
        return remainingCapacity;
    }


    public void setRemainingCapacity(int remainingCapacity) {
        this.remainingCapacity = remainingCapacity;
    }
}