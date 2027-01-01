package com.mytoy.mytoy.mapper;

import com.mytoy.mytoy.dto.Team;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TeamMapper {

    List<Team> findAll();
}
