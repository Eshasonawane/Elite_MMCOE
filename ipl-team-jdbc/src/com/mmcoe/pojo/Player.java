package com.mmcoe.pojo;

public class Player {

	private int jerseyNo;
	private String name;
	private double amount;
	private String role;

	public Player() {
		// TODO Auto-generated constructor stub
	}

	public Player(int jerseyNo, String name, double amount, String role) {
		this.jerseyNo = jerseyNo;
		this.name = name;
		this.amount = amount;
		this.role = role;
	}

	public int getJerseyNo() {
		return jerseyNo;
	}

	public void setJerseyNo(int jerseyNo) {
		this.jerseyNo = jerseyNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "Player [jerseyNo=" + jerseyNo + ", name=" + name + ", amount=" + amount + ", role=" + role + "]";
	}

}
