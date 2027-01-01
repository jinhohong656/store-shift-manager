package com.mytoy.mytoy.controller;


import com.mytoy.mytoy.dto.Team;
import com.mytoy.mytoy.service.TeamService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TeamController {

    private final TeamService teamService;

    public TeamController(TeamService teamService){
        this.teamService = teamService;
    }

    @GetMapping("/teams")
    public List<Team> getTeam(){
        return teamService.ffindAll();
    }


}
