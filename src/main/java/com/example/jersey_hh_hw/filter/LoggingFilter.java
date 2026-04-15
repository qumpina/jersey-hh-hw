package com.example.jersey_hh_hw.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class LoggingFilter implements Filter {

  private static final Logger logger = LoggerFactory.getLogger(LoggingFilter.class);

  @Override
  public void doFilter(jakarta.servlet.ServletRequest request,
                       jakarta.servlet.ServletResponse response,
                       FilterChain chain)
      throws IOException, ServletException {

    HttpServletRequest httpRequest = (HttpServletRequest) request;

    ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(httpRequest);

    long startTime = System.currentTimeMillis();

    chain.doFilter(wrappedRequest, response);

    long duration = System.currentTimeMillis() - startTime;

    String method = httpRequest.getMethod();
    String uri = httpRequest.getRequestURI();

    logger.info("{} {} - {} ms", method, uri, duration);

    if (method.equals("POST")) {
      byte[] content = wrappedRequest.getContentAsByteArray();
      if (content.length > 0) {
        String body = new String(content, StandardCharsets.UTF_8);
        logger.info("Body: {}", body);
      }
    }
  }
}