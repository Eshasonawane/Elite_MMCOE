package com.mmcoe.dao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.mmcoe.pojo.Player;
import com.mmcoe.pojo.Team;

public class IplDaoImpl implements IplDao {

	private List<Team> teams;
	private List<Player> players;
	
	public IplDaoImpl() {
		
		 try (Stream<String> lines =
	                Files.lines(Paths.get("src/teams.txt"))) {

	            teams = lines.map(line -> {

	                String[] record = line.split(",");

	                return new Team(
	                        Integer.parseInt(record[0]),
	                        record[1]
	                );

	            }).collect(Collectors.toList());

	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        try (Stream<String> lines =
	                Files.lines(Paths.get("src/players.txt"))) {

	            players = lines.map(line -> {

	                String[] record = line.split(",");

	                return new Player(
	                        Integer.parseInt(record[0]),
	                        record[1],
	                        Double.parseDouble(record[2]),
	                        record[3]
	                );

	            }).collect(Collectors.toList());

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
		
		
	
	@Override
	public void addTeam(Team team) {
		teams.add(team);
	}

	@Override
	public Optional<Team> findTeamById(int teamId) {
		return teams.stream().filter(team->team.getId()==teamId).findFirst();
	}
	@Override
	public void bidPlayer(int teamId, Player player, double bidAmount) {
		
		findTeamById(teamId).ifPresent(team->{
			player.setAmount(bidAmount);
			team.getPlayers().add(player);
			
		});
		
	}

	@Override
	public Optional<Player> findPlayer(int teamId, int jerseyNo) {
		return findTeamById(teamId).flatMap(team->team.getPlayers().stream().filter(player->player.getJerseyNo()==jerseyNo).findFirst());
	}

	@Override
	public void deletePlayer(int teamId, int jerseyNo) {
		findTeamById(teamId).ifPresent(team->team.getPlayers().removeIf(player->player.getJerseyNo()==jerseyNo));
		
	}

	@Override
	public List<Team> findAllTeams() {
		return teams;
	}
	

	
}
