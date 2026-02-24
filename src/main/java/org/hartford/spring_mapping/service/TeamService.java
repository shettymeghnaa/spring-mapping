package org.hartford.spring_mapping.service;

import org.hartford.spring_mapping.model.Player;
import org.hartford.spring_mapping.model.Team;
import org.hartford.spring_mapping.repository.PlayerRepository;
import org.hartford.spring_mapping.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TeamService {
    @Autowired
    TeamRepository teamRepository;
    @Autowired
    PlayerRepository playerRepository;

    public Team addTeam(Team team){
        return teamRepository.save(team);
    }
    public List<Team> findall(){
        return teamRepository.findAll();
    }
    public Team findById(Long id){
        return teamRepository.findById(id).orElse(null);
    }
    public List<Player> getPlayerByTeamId(Long id){
        Team t = findById(id);
        return t.getPlayers();
    }
    public boolean deleteById(Long id){
        if(teamRepository.existsById(id)){
            teamRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
