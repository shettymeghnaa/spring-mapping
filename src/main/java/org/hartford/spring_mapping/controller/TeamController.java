package org.hartford.spring_mapping.controller;

import org.hartford.spring_mapping.model.Player;
import org.hartford.spring_mapping.model.Team;
import org.hartford.spring_mapping.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {
    @Autowired
    TeamService teamService;

    @PostMapping
    public Team addTeam(@RequestBody Team team){
        return teamService.addTeam(team);
    }
    @GetMapping("/{id}")
    public Team findById(@PathVariable Long id){
        return teamService.findById(id);
    }
    @GetMapping
    public List<Team> findAll(){
        return teamService.findall();
    }
    @GetMapping("/p/{id}")
    public List<Player> findPlayerByTeamId(@PathVariable Long id){
        return teamService.getPlayerByTeamId(id);
    }
    @DeleteMapping("/{id}")
    public boolean deleteById(@PathVariable Long id){
        return teamService.deleteById(id);
    }
//    @GetMapping("/bind/{playerid}/{teamid}")
//    public Team bindPlayerToTeam(Long playerid, Long teamid){
//        return teamService.bindPlayerToTeam(playerid,teamid);
//    }
}
