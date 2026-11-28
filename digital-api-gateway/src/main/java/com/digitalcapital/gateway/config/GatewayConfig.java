package com.digitalcapital.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;

import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class GatewayConfig {

    @Bean
    public RouterFunction<ServerResponse> gatewayRoutes() {

        return GatewayRouterFunctions.route("auth-service")
                .route(
                        RequestPredicates.path("/api/auth/**"),
                        HandlerFunctions.http()
                )
                .filter(LoadBalancerFilterFunctions.lb("digital-auth-service"))
                .build()

                .and(
                        GatewayRouterFunctions.route("campaign-service")
                                .route(
                                        RequestPredicates.path("/api/campaigns/**"),
                                        HandlerFunctions.http()
                                )
                                .filter(LoadBalancerFilterFunctions.lb("digital-campaign-service"))
                                .build()
                )

                .and(
                        GatewayRouterFunctions.route("contribution-service")
                                .route(
                                        RequestPredicates.path("/api/contributions/**"),
                                        HandlerFunctions.http()
                                )
                                .filter(LoadBalancerFilterFunctions.lb("digital-contribution-service"))
                                .build()
                )

                .and(
                        GatewayRouterFunctions.route("payment-service")
                                .route(
                                        RequestPredicates.path("/api/payments/**"),
                                        HandlerFunctions.http()
                                )
                                .filter(LoadBalancerFilterFunctions.lb("digital-payment-service"))
                                .build()
                );
    }
}