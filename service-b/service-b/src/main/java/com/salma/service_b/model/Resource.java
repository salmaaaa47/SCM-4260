package com.salma.service_b.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Resource {

    @Id
    private String resourceId;

    private int totalCapacity;

    private int availableCapacity;


    public Resource() {
    }


    public Resource(String resourceId, int totalCapacity, int availableCapacity) {
        this.resourceId = resourceId;
        this.totalCapacity = totalCapacity;
        this.availableCapacity = availableCapacity;
    }


    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        this.totalCapacity = totalCapacity;
    }

    public int getAvailableCapacity() {
        return availableCapacity;
    }

    public void setAvailableCapacity(int availableCapacity) {
        this.availableCapacity = availableCapacity;
    }
}