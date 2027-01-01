package com.mytoy.mytoy.mapper;

import com.mytoy.mytoy.dto.Zone;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ZoneMapper {

    List<Zone> findAll();
}