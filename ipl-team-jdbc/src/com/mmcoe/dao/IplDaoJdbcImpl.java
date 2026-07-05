package com.mmcoe.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mmcoe.pojo.Player;
import com.mmcoe.pojo.Team;

import jdbc_pro.JdbcFactory;

public class IplDaoJdbcImpl implements IplDao {

	@Override
	public void addTeam(Team team) {
		
		String sql="INSERT INTO teams VALUES (?,?)";
		
		
		try {
			Connection conn=JdbcFactory.getConnection();
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setInt(1, team.getId());
			ps.setString(2, team.getName());
			ps.executeUpdate();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
		
	}
	
	@Override
	public void addPlayer(Player player) {

	    String sql = "Insert INTO players VALUES (?, ?, ?, ?)";

	    try {
	        Connection conn = JdbcFactory.getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql);

	        ps.setInt(1, player.getJerseyNo());
	        ps.setString(2, player.getName());
	        ps.setDouble(3, player.getAmount());
	        ps.setString(4, player.getRole());

	        ps.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public Optional<Team> findTeamById(int teamId) {
		String sql="Select * from teams where id = ?";
		
		try {
			Connection conn=JdbcFactory.getConnection();
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setInt(1, teamId);
			
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				Team team=new Team();
				team.setId(rs.getInt("id"));
				team.setName(rs.getString("name"));
				
				return Optional.of(team);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return Optional.empty();
	}

	@Override
	public void bidPlayer(int teamId, Player player, double bidAmount) {
		String updatePlayer =
                "Update players set amount = ? WHERE jersey_no = ?";

        String insertTeamPlayer =
                "INSERT into team_players VALUES (?, ?)";

        try {
            Connection conn = JdbcFactory.getConnection();

            PreparedStatement ps1 =
                    conn.prepareStatement(updatePlayer);

            ps1.setDouble(1, bidAmount);
            ps1.setInt(2, player.getJerseyNo());
            ps1.executeUpdate();

            PreparedStatement ps2 =
                    conn.prepareStatement(insertTeamPlayer);

            ps2.setInt(1, teamId);
            ps2.setInt(2, player.getJerseyNo());
            ps2.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
		
	}

	@Override
	public Optional<Player> findPlayer(int teamId, int jerseyNo) {
		String sql="Select p.* from players p "+
				"Join team_players tp "+
				"On p.jersey_no =tp.jersey_no "+
				"Where tp.team_id = ? And p.jersey_no = ?";
		try {
	        Connection conn = JdbcFactory.getConnection();

	        PreparedStatement ps = conn.prepareStatement(sql);

	        ps.setInt(1, teamId);
	        ps.setInt(2, jerseyNo);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            Player player = new Player();

	            player.setJerseyNo(rs.getInt(1));
	            player.setName(rs.getString(2));
	            player.setAmount(rs.getDouble(3));
	            player.setRole(rs.getString(4));

	            return Optional.of(player);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

		return Optional.empty();
	}

	@Override
	public void deletePlayer(int teamId, int jerseyNo) {
		
		String sql="Delete From team_players "+
		"where team_id= ? and jersey_no = ?";
		try {
            Connection conn = JdbcFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, teamId);
            ps.setInt(2, jerseyNo);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
		
	}

	@Override
	public List<Team> findAllTeams() {

	    String sql = "SELECT * FROM teams";

	    List<Team> teams = new ArrayList<>();

	    try {
	        Connection conn = JdbcFactory.getConnection();
	        Statement stmt = conn.createStatement();

	        ResultSet rs = stmt.executeQuery(sql);

	        while (rs.next()) {

	            Team team = new Team();

	            team.setId(rs.getInt(1));
	            team.setName(rs.getString(2));

	            String playerSql =
	                    "SELECT p.* FROM players p " +
	                    "JOIN team_players tp " +
	                    "ON p.jersey_no = tp.jersey_no " +
	                    "WHERE tp.team_id = ?";

	            PreparedStatement ps = conn.prepareStatement(playerSql);
	            ps.setInt(1, team.getId());

	            ResultSet prs = ps.executeQuery();

	            while (prs.next()) {

	                Player player = new Player();

	                player.setJerseyNo(prs.getInt(1));
	                player.setName(prs.getString(2));
	                player.setAmount(prs.getDouble(3));
	                player.setRole(prs.getString(4));

	                team.getPlayers().add(player);
	            }

	            teams.add(team);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return teams;
	}

	
}
