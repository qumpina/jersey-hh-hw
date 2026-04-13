package com.example.jersey_hh_hw.config;

import com.example.jersey_hh_hw.AdvertisementResource;
import com.example.jersey_hh_hw.filter.LoggingFilter;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JerseyConfig extends ResourceConfig {

  public JerseyConfig() {
    register(AdvertisementResource.class);
    register(org.glassfish.jersey.jackson.JacksonFeature.class);
    register(LoggingFilter.class);
  }
}