package com.ApiAGateway.ApiGateWay.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//the code you've written is an example of static routing in Spring Cloud Gateway.
@Configuration
public class Configclass {
    @Bean
    public RouteLocator customrotelocater(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("address-service", r -> r.path("/address/**").uri("lb://addressms"))
                .route("student-service", r -> r.path("/student/**").uri("lb://studentms"))
                .build();

    }

    }
//http://apl-7vqks04:9090/studentms/student/2