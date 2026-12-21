package com.salma.service_b.controller;

import com.salma.service_b.model.Resource;
import com.salma.service_b.service.ResourceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resources")
public class ResourceController {

    private final ResourceService service;

    public ResourceController(ResourceService service) {
        this.service = service;
    }


    @GetMapping
    public List<Resource> getAllResources() {
        return service.getAllResources();
    }


    @GetMapping("/{id}")
    public Resource getResourceById(@PathVariable String id) {
        return service.getResourceById(id);
    }


    @PostMapping
    public Resource createResource(@RequestBody Resource resource) {
        return service.saveResource(resource);
    }

}