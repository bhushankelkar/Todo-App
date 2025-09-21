package com.todoapp.todo.controller;

import com.todoapp.todo.dto.PartnerUserDTO;
import com.todoapp.todo.service.PartnerServiceClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/todo")
@RequiredArgsConstructor
@Slf4j
public class PartnerProxyController {

    private final PartnerServiceClient partnerServiceClient;

    @GetMapping("/partner-user/{uuid}")
    public PartnerUserDTO getPartnerUserFromPartnerService(@PathVariable UUID uuid) {
        log.info("Call partner service");
        return partnerServiceClient.getUserInfo(uuid);
    }
}
