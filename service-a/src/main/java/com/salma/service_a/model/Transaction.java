package com.salma.service_a.model;
import jakarta.validation.constraints.NotBlank;

public class Transaction {

    @NotBlank
private String transactionId;

@NotBlank
private String resourceId;

@NotBlank
private String operation;

@NotBlank
private String userId;

@NotBlank
private String courseId;

@NotBlank
private String teamId;

private int seats;

private boolean active;
    public Transaction() {
    }

    public Transaction(String transactionId, String resourceId, String operation, String userId) {
        this.transactionId = transactionId;
        this.resourceId = resourceId;
        this.operation = operation;
        this.userId = userId;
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

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getCourseId() {
    return courseId;
}

public void setCourseId(String courseId) {
    this.courseId = courseId;
}

public String getTeamId() {
    return teamId;
}

public void setTeamId(String teamId) {
    this.teamId = teamId;
}

public int getSeats() {
    return seats;
}

public void setSeats(int seats) {
    this.seats = seats;
}

public boolean isActive() {
    return active;
}

public void setActive(boolean active) {
    this.active = active;
}
}