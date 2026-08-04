package com.univo.backend_app.controllers;

import com.univo.backend_app.models.RelicDTO;
import com.univo.backend_app.models.RewardDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.univo.backend_app.services.RelicService;

import java.util.List;

@RestController
@RequestMapping("/api/relics")
public class RelicController {

    private final RelicService relicService;

    public RelicController(RelicService relicService) {
        this.relicService = relicService;
    }

    @GetMapping
    public RelicDTO buscarRelic(@RequestParam String name) {
        return relicService.buscarRelic(name);
    }
}