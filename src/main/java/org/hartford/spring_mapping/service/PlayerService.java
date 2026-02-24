package org.hartford.spring_mapping.service;

import org.hartford.spring_mapping.model.Player;
import org.hartford.spring_mapping.model.Team;
import org.hartford.spring_mapping.repository.PlayerRepository;
import org.hartford.spring_mapping.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {
    @Autowired
    PlayerRepository playerRepository;
    @Autowired
    TeamRepository teamRepository;

    public List<Player>  findall(){
        return playerRepository.findAll();
    }

    public Player findById(Long id){
        return playerRepository.findById(id).orElse(null);
    }

    public Player addPlayer(Player player){
        return playerRepository.save(player);
    }

    public Team getTeamByPlayerId(Long id){
        Player p = findById(id);
        return p.getTeam();
    }

    public boolean removeById(Long id){
        if(playerRepository.existsById(id)){
            playerRepository.deleteById(id);
            return true;
        }
        return false;
    }
    public Player bindTeamToPlayer(Long playerid, Long teamid){
        Player p= findById(playerid);
        Team t = teamRepository.findById(teamid).orElse(null);
        p.setTeam(t);
        return playerRepository.save(p);
    }
}
