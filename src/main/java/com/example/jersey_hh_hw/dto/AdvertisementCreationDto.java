package com.example.jersey_hh_hw.dto;

public record AdvertisementCreationDto(
    String name,
    String description,
    Integer price
) {
}
