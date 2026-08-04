package com.univo.backend_app.controllers;

import com.univo.backend_app.models.RelicDTO;
import com.univo.backend_app.repositories.RelicRepository;
import com.univo.backend_app.services.RelicService;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/relics")
@CrossOrigin(origins = "http://localhost:4200")
public class RelicController {


    private final RelicService relicService;
    private final RelicRepository relicRepository;


    public RelicController(
            RelicService relicService,
            RelicRepository relicRepository
    ) {

        this.relicService = relicService;
        this.relicRepository = relicRepository;

    }



    @GetMapping
    public List<RelicDTO> obtenerTodas() {

        return relicRepository.findAll();

    }



    @GetMapping("/search")
    public RelicDTO buscarRelic(
            @RequestParam String name
    ) {

        return relicService.buscarRelic(name);

    }

}