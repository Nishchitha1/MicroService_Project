package com.example.API.Gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class LoggingFilter implements GlobalFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange,
                             GatewayFilterChain chain) {

        String method = exchange.getRequest().getMethod().toString();
        String path = exchange.getRequest().getURI().getPath();
        String query = exchange.getRequest().getURI().getQuery();

        log.info("====================================");
        log.info("Method      : {}", method);
        log.info("Path        : {}", path);
        log.info("Query Param : {}", query);

        return chain.filter(exchange)
                .then(Mono.fromRunnable(() -> {
                    log.info("Response Status : {}",
                            exchange.getResponse().getStatusCode());
                    log.info("====================================");
                }));
    }
}