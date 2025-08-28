package com.Pratyagra.OrderService.Configurations;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class CircuitBreakerConfiguration {

    @Bean
    public CircuitBreakerRegistry circuitBreakerRegistry(){
        CircuitBreakerConfig config = CircuitBreakerConfig.custom().
                automaticTransitionFromOpenToHalfOpenEnabled(true)
                .minimumNumberOfCalls(5).slidingWindowSize(5).waitDurationInOpenState(Duration.ofSeconds(5)).permittedNumberOfCallsInHalfOpenState(3).build();
        CircuitBreakerRegistry registry = CircuitBreakerRegistry.of(config);
        return registry;
    }

    @Bean
    public CircuitBreaker getCircuitBreaker(CircuitBreakerRegistry registry){
        return registry.circuitBreaker("Pratyagra-Circuit-Breaker");
    }
}
