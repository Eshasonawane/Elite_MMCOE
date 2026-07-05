package com.mmcoe.service;

import java.util.List;
import java.util.Map;

import com.mmcoe.dao.IplDao;
import com.mmcoe.pojo.Player;
import com.mmcoe.pojo.Team;

public class IplServiceImpl implements IplService {

	private IplDao dao;

	public IplServiceImpl(IplDao dao) {
		this.dao = dao;
	}

	@Override
	public void addTeam(Team team) {
		dao.addTeam(team);

	}

	@Override
	public Team findTeamById(int teamId) throws TeamNotFoundException {
		Team team = dao.findTeamById(teamId);
		if (team == null) {
			throw new TeamNotFoundException("Team not found with id: " + teamId);
		}
		return team;
	}

	@Override
	public void bidPlayer(int teamId, Player player, double bidAmount)
			throws TeamNotFoundException, BidFailedException, AlreadySoldException {
		
		for (Team team : dao.findAllTeams()) {
			for (Player p : team.getPlayers()) {

				if (p.getJerseyNo() == player.getJerseyNo()) {
					throw new AlreadySoldException(player.getName() + " is already sold to " + team.getName());
				}
			}
		}

		if (bidAmount < player.getAmount()) {
			throw new BidFailedException("Bid amount is less than player amount");
		}
		dao.bidPlayer(teamId, player, bidAmount);

	}

	@Override
	public Player findPlayer(int teamId, int jerseyNo) throws TeamNotFoundException, PlayerNotFoundException {
		findTeamById(teamId);

		Player player = dao.findPlayer(teamId, jerseyNo);

		if (player == null) {
			throw new PlayerNotFoundException("Player not found with jersey no: " + jerseyNo);
		}

		return player;
	}

	@Override
	public void deletePlayer(int teamId, int jerseyNo) throws TeamNotFoundException, PlayerNotFoundException {
		findTeamById(teamId);
		findPlayer(teamId, jerseyNo);

		dao.deletePlayer(teamId, jerseyNo);

	}

	@Override
	public List<Team> findAllTeams() {
		return dao.findAllTeams();
	}

}
