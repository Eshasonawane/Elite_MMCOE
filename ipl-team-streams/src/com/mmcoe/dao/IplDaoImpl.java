package com.mmcoe.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.mmcoe.pojo.Player;
import com.mmcoe.pojo.Team;

public class IplDaoImpl implements IplDao {

	private List<Team> teams;
	
	public IplDaoImpl() {
		teams=new ArrayList<>();
	}
	@Override
	public void addTeam(Team team) {
		teams.add(team);
	}

	@Override
	public Team findTeamById(int teamId) {
		for(Team t:teams)
		{
			if(t.getId()==teamId)
			{
				return t;
			}
		}
		return null;
	}
	@Override
	public void bidPlayer(int teamId, Player player, double bidAmount) {
		
		Team team=findTeamById(teamId);
		
		if(bidAmount >= player.getAmount())
		{
			player.setAmount(bidAmount);
			
			team.getPlayers().add(player);
		}
		
	}

	@Override
	public Player findPlayer(int teamId, int jerseyNo) {
		Team team=findTeamById(teamId);
		for(Player p:team.getPlayers())
		{
			if(p.getJerseyNo()==jerseyNo)
			{
				return p;
			}
		}
		return null;
	}

	@Override
	public void deletePlayer(int teamId, int jerseyNo) {
		Team team=findTeamById(teamId);
		
		Player player=findPlayer(teamId, jerseyNo);
		
		team.getPlayers().remove(player);
		
	}

	@Override
	public List<Team> findAllTeams() {
		return teams;
	}
	

	
}
