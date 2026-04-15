package com.example.jersey_hh_hw.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record AdvertisementCreationDto(
    @NotBlank(message = "Name is mandatory")
    String name,
    String description,
    @Positive(message = "Price must be positive")
    Integer price
) {
}
