package com.mmcoe.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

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
	public void addPlayer(Player player) {
	    dao.addPlayer(player);
	}

	@Override
	public Team findTeamById(int teamId) throws TeamNotFoundException {
		
		return dao.findTeamById(teamId).orElseThrow(()-> new TeamNotFoundException("Team not found with id: "+teamId));
		
	}

	@Override
	public void bidPlayer(int teamId, Player player, double bidAmount)
			throws TeamNotFoundException, BidFailedException, AlreadySoldException {
		
		findTeamById(teamId);
		boolean alreadySold = dao.findAllTeams().stream()
				.anyMatch(team->team.getPlayers().stream()
						.anyMatch(p->p.getJerseyNo()==player.getJerseyNo()));
		if(alreadySold)
		{
			throw new AlreadySoldException(player.getName()+" is already sold");
		}
		if(bidAmount<player.getAmount())
		{
			throw new BidFailedException("Bid Amount is less than player amount");
		}

		dao.bidPlayer(teamId, player, bidAmount);
	}

	@Override
	public Player findPlayer(int teamId, int jerseyNo) throws TeamNotFoundException, PlayerNotFoundException {
		findTeamById(teamId);

		return dao.findPlayer(teamId, jerseyNo).orElseThrow(()->new PlayerNotFoundException("Player not found with jersey no: "+jerseyNo));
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
