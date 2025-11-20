package com.example.pruebapuntored.client;

import com.example.pruebapuntored.dto.*;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class PuntoredClient {

    private final WebClient webClient;

    public PuntoredClient(WebClient.Builder builder) {
        this.webClient = builder
                .baseUrl("https://us-central1-puntored-dev.cloudfunctions.net/technicalTest-developer/api")
                .build();
    }

    public String authenticate() {
        AuthRequest request = new AuthRequest("user0147", "#3Q34Sh0NlDS");

        AuthResponse response = webClient.post()
                .uri("/auth")
                .header("x-api-key",
                        "mtrQF6Q11eosqyQnkMY0JGFbGqcxVg5icvfVnX1ifIyWDvwGApJ8WUM8nHVrdSkN")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(AuthResponse.class)
                .block();

        return response.getToken();
    }

    public List<SupplierDto> getSuppliers() {

        String token = authenticate();

        return webClient.get()
                .uri("/getSuppliers")
                .header("authorization", token)
                .retrieve()
                .bodyToFlux(SupplierDto.class)
                .collectList()
                .block();
    }

    public BuyResponse buy(BuyRequest request) {

        String token = authenticate();

        return webClient.post()
                .uri("/buy")
                .header("authorization", token)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(BuyResponse.class)
                .block();
    }
}
