package com.mytoy.mytoy.controller;

import com.mytoy.mytoy.dto.Zone;
import com.mytoy.mytoy.service.ZoneService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
public class ZoneController {

    private final ZoneService zoneService;

    public ZoneController(ZoneService zoneService) {
        this.zoneService = zoneService;
    }

    @GetMapping("/zones")
    public List<Zone> getZones() {
        return zoneService.findAll();
    }

}
