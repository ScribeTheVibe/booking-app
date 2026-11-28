package com.bookingapp.bookingapp.dto;

import com.bookingapp.bookingapp.entity.BookableResource;
import com.bookingapp.bookingapp.entity.ResourceType;

import java.math.BigDecimal;

public record ResourceResponse(
        Long id,
        String name,
        String description,
        ResourceType type,
        BigDecimal unitPrice,
        int totalCapacity
) {
    public static ResourceResponse from(BookableResource resource) {
        return new ResourceResponse(
                resource.getId(), resource.getName(), resource.getDescription(),
                resource.getType(), resource.getUnitPrice(), resource.getTotalCapacity());
    }
}