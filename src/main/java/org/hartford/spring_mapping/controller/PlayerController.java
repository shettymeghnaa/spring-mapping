package org.hartford.spring_mapping.controller;

import org.hartford.spring_mapping.model.Player;
import org.hartford.spring_mapping.model.Team;
import org.hartford.spring_mapping.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {
    @Autowired
    PlayerService playerService;
    @PostMapping
    public Player addPlayer(@RequestBody Player player){
        return playerService.addPlayer(player);
    }
    @GetMapping
    public List<Player> findall(){
        return playerService.findall();
    }
    @GetMapping("/{id}")
    public Player findById(@PathVariable Long id){
        return playerService.findById(id);
    }
    @GetMapping("/t/{id}")
    public Team getTeamByPlayerId(@PathVariable Long id){
        return playerService.getTeamByPlayerId(id);
    }
    @DeleteMapping("/{id}")
    public boolean deleteById(@PathVariable Long id){
        return playerService.removeById(id);
    }
    @GetMapping("/bind/{playerid}/{teamid}")
    public Player bindTeamToPlayer(@PathVariable Long playerid, @PathVariable Long teamid){
        return playerService.bindTeamToPlayer(playerid,teamid);
    }
}
