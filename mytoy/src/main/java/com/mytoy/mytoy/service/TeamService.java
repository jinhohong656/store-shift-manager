package com.mytoy.mytoy.service;

import com.mytoy.mytoy.dto.Team;
import com.mytoy.mytoy.mapper.TeamMapper;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TeamService {

    private final TeamMapper teamMapper;

    public  TeamService(TeamMapper teamMapper){
        this.teamMapper = teamMapper;
    }

   public List<Team> ffindAll(){


        return teamMapper.findAll();
   }

}
