package com.banking.gatewayservice.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfiguration {

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder){
        return builder.routes()
                .route("account-service",
                        f->f.path("/api/v1/accounts/**")
                                .uri("lb://ACCOUNT-SERVICE")
                )
                .route("card-service",
                        f->f.path("/api/v1/cards/**")
                                .uri("lb://CARD-SERVICE")
                )
                .route("customer-service",
                        f->f.path("/api/v1/customers/**")
                                .uri("lb://CUSTOMER-SERVICE")
                )
                .route("loan-service",
                        f->f.path("/api/v1/loans/**")
                                .uri("lb://LOANS-SERVICE")
                )
                .route("transaction-service",
                        f->f.path("/api/v1/transactions/**")
                                .uri("lb://TRANSACTION-SERVICE")
                )
                .build();
    }
}
