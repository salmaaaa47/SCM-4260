package com.salma.service_b.service;

import com.salma.service_b.model.Resource;
import com.salma.service_b.repository.ResourceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService {

    private final ResourceRepository repository;

    public ResourceService(ResourceRepository repository) {
        this.repository = repository;
    }


    public List<Resource> getAllResources() {
        return repository.findAll();
    }


    public Resource getResourceById(String id) {
        return repository.findById(id).orElse(null);
    }


    public Resource saveResource(Resource resource) {
        return repository.save(resource);
    }
    public Resource reserveCapacity(String resourceId, int amount) {

    Resource resource = getResourceById(resourceId);

    if (resource == null) {
        return null;
    }

    if (amount <= 0) {
        return null;
    }

    if (resource.getAvailableCapacity() < amount) {
        return null;
    }

    resource.setAvailableCapacity(
            resource.getAvailableCapacity() - amount
    );

    return repository.save(resource);
}


public Resource releaseCapacity(String resourceId, int amount) {

    Resource resource = getResourceById(resourceId);

    if (resource == null) {
        return null;
    }

    if (amount <= 0) {
        return null;
    }

    if (resource.getAvailableCapacity() + amount > resource.getTotalCapacity()) {
        return null;
    }

    resource.setAvailableCapacity(
            resource.getAvailableCapacity() + amount
    );

    return repository.save(resource);
}


public Resource adjustCapacity(String resourceId, int amount) {

    Resource resource = getResourceById(resourceId);

    if (resource == null) {
        return null;
    }

    int newCapacity = resource.getAvailableCapacity() + amount;

    if (newCapacity < 0 || newCapacity > resource.getTotalCapacity()) {
        return null;
    }

    resource.setAvailableCapacity(newCapacity);

    return repository.save(resource);
}

}