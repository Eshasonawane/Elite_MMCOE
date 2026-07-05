package com.mmcoe.pojo;

import java.util.ArrayList;
import java.util.List;

public class Team {

	private int id;
	private String name;
	private List<Player> players;
	
	public Team() {
		players=new ArrayList<Player>();
	}
	public Team(int id, String name) {
		this.id = id;
		this.name = name;
		players=new ArrayList<Player>();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Player> getPlayers() {
		return players;
	}
	public void setPlayers(List<Player> players) {
		this.players = players;
	}
	@Override
	public String toString() {
		return "Team [id=" + id + ", name=" + name + "]";
	}
	
	
}
