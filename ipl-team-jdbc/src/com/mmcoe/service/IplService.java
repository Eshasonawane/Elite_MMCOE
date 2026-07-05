package com.mmcoe.service;

import java.util.List;
import java.util.Map;

import com.mmcoe.pojo.Player;
import com.mmcoe.pojo.Team;

public interface IplService {
	void addTeam(Team team);
	
	void addPlayer(Player player);

	Team findTeamById(int teamId) throws TeamNotFoundException;

	void bidPlayer(int teamId, Player player, double bidAmount) throws TeamNotFoundException,BidFailedException,AlreadySoldException;

	Player findPlayer(int teamId, int jerseyNo) throws TeamNotFoundException,PlayerNotFoundException;

	void deletePlayer(int teamId, int jerseyNo) throws TeamNotFoundException,PlayerNotFoundException;

	List<Team> findAllTeams();
}
