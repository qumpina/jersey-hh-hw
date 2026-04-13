package com.example.jersey_hh_hw.filter;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Provider
public class LoggingFilter implements ContainerRequestFilter, ContainerResponseFilter {

  private static final Logger logger = LoggerFactory.getLogger(LoggingFilter.class);

  @Override
  public void filter(ContainerRequestContext requestContext) throws IOException {
    logger.info("=== Входящий запрос ===");
    logger.info("Метод: {}", requestContext.getMethod());
    logger.info("Путь: {}", requestContext.getUriInfo().getRequestUri());
    logger.info("Заголовки: {}", requestContext.getHeaders());

    if (!requestContext.getUriInfo().getQueryParameters().isEmpty()) {
      logger.info("Параметры: {}", requestContext.getUriInfo().getQueryParameters());
    }
  }

  @Override
  public void filter(ContainerRequestContext requestContext,
                     ContainerResponseContext responseContext) throws IOException {
    logger.info("=== Исходящий ответ ===");
    logger.info("Статус: {}", responseContext.getStatus());
    logger.info("Тип: {}", responseContext.getMediaType());
  }
}