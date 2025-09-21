package com.todoapp.todo.service;

import com.todoapp.todo.dto.PartnerUserDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PartnerServiceClient {

    private final WebClient partnerServiceWebClient;

    public PartnerUserDTO getUserInfo(UUID uuid) {
        try {
            return partnerServiceWebClient
                    .get()
                    .uri("/partner/user/{uuid}", uuid)
                    .retrieve()
                    .bodyToMono(PartnerUserDTO.class)
                    .block(); // blocking call
        } catch (Exception ex) {
            log.error("Failed to fetch user from partner-service: {}", ex.getMessage());
            return null; // or throw new PartnerServiceException(uuid)
        }
    }
}
