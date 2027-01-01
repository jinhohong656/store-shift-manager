package com.mytoy.mytoy.service;

import com.mytoy.mytoy.dto.Zone;
import com.mytoy.mytoy.mapper.ZoneMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZoneService {

    private final ZoneMapper zoneMapper;

    public ZoneService(ZoneMapper zoneMapper) {
        this.zoneMapper = zoneMapper;
    }

    public List<Zone> findAll() {
        return zoneMapper.findAll();
    }
}