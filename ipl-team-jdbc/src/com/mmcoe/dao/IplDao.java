package com.mmcoe.dao;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.mmcoe.pojo.Player;
import com.mmcoe.pojo.Team;

public interface IplDao {

    void addTeam(Team team);
    
    void addPlayer(Player player);
    
    Optional<Team> findTeamById(int teamId);
    
    void bidPlayer(int teamId,Player player,double bidAmount);
    
    Optional<Player> findPlayer (int teamId,int jerseyNo);
    
    void deletePlayer(int teamId,int jerseyNo);
    
    List<Team> findAllTeams();
    
    
}
