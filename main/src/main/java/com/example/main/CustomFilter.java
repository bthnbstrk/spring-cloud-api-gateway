package com.example.main;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

public class CustomFilter implements GatewayFilter {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        System.out.println("Geçit Yolu süzgeci çalışıyor!");

        if(isProtected(exchange.getRequest())){
            System.out.println("Esirgemeli " + exchange.getRequest().getURI());
            if(!isAllowed(exchange.getRequest())){
                System.out.println("İzin verilmedi! Yetkisiz kullanıcı" );
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }
            System.out.println("İstek geçti: " +  exchange.getRequest().getURI());
        }
        return chain.filter(exchange);
    }

    private boolean isProtected(ServerHttpRequest request) {
        String uri = request.getURI().toString();
        return uri.contains("/module2");
    }

    private boolean isAllowed(ServerHttpRequest request){
        if(!request.getHeaders().containsHeader("MyHeader")){
            return false;
        }

        String header  = request.getHeaders().getFirst("MyHeader");
        return header.contains("token");
    }
}
