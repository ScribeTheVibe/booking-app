package com.bookingapp.bookingapp.controller;

import com.bookingapp.bookingapp.dto.ResourceResponse;
import com.bookingapp.bookingapp.entity.ResourceStatusFilter;
import com.bookingapp.bookingapp.service.ResourceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
public class ResourceAccessController {

    private final ResourceService resourceService;

    @GetMapping
    public List<ResourceResponse> listActiveResources() {
        return resourceService.findResources(ResourceStatusFilter.ACTIVE).stream()
                .map(ResourceResponse::from)
                .toList();
    }
}