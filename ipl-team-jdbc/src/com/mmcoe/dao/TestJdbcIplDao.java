package com.mmcoe.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.Scanner;

import com.mmcoe.pojo.Player;
import com.mmcoe.pojo.Team;
import com.mmcoe.service.IplService;
import com.mmcoe.service.IplServiceImpl;

import jdbc_pro.JdbcFactory;

public class TestJdbcIplDao {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IplDao dao = new IplDaoJdbcImpl();
        IplService service = new IplServiceImpl(dao);

        int choice;

        do {
            System.out.println("\n===== IPL AUCTION =====");
            System.out.println("1. Add Team");
            System.out.println("2. Add Player");
            System.out.println("3. Bid Player");
            System.out.println("4. Find Team By ID");
            System.out.println("5. Find Player");
            System.out.println("6. Delete Player");
            System.out.println("7. Display All Teams");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {

                case 1:
                    System.out.print("Enter Team ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Team Name: ");
                    String name = sc.nextLine();

                    service.addTeam(new Team(id, name));

                    System.out.println("Team added successfully");
                    break;

                case 2:
                    System.out.print("Enter Jersey No: ");
                    int addJerseyNo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Player Name: ");
                    String playerName = sc.nextLine();

                    System.out.print("Enter Base Amount: ");
                    double amount = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Enter Role: ");
                    String role = sc.nextLine();

                    Player newPlayer =
                            new Player(addJerseyNo, playerName, amount, role);

                    service.addPlayer(newPlayer);

                    System.out.println("Player added successfully");
                    break;

                case 3:
                    System.out.print("Enter Team ID: ");
                    int teamId = sc.nextInt();

                    System.out.print("Enter Player Jersey No: ");
                    int bidJerseyNo = sc.nextInt();

                    System.out.print("Enter Bid Amount: ");
                    double bidAmount = sc.nextDouble();

                    Player player = null;

                    String sql = "SELECT * FROM players WHERE jersey_no = ?";

                    Connection conn = JdbcFactory.getConnection();
                    PreparedStatement ps = conn.prepareStatement(sql);

                    ps.setInt(1, bidJerseyNo);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        player = new Player();

                        player.setJerseyNo(rs.getInt(1));
                        player.setName(rs.getString(2));
                        player.setAmount(rs.getDouble(3));
                        player.setRole(rs.getString(4));
                    }

                    if (player == null) {
                        System.out.println("Player not found");
                        break;
                    }

                    service.bidPlayer(teamId, player, bidAmount);

                    System.out.println("Player sold successfully");
                    break;

                case 4:
                    System.out.print("Enter Team ID: ");
                    int findTeamId = sc.nextInt();

                    Team team = service.findTeamById(findTeamId);

                    System.out.println(team);
                    break;

                case 5:
                    System.out.print("Enter Team ID: ");
                    int playerTeamId = sc.nextInt();

                    System.out.print("Enter Jersey No: ");
                    int findJerseyNo = sc.nextInt();

                    Player foundPlayer =
                            service.findPlayer(playerTeamId, findJerseyNo);

                    System.out.println(foundPlayer);
                    break;

                case 6:
                    System.out.print("Enter Team ID: ");
                    int deleteTeamId = sc.nextInt();

                    System.out.print("Enter Jersey No: ");
                    int deleteJerseyNo = sc.nextInt();

                    service.deletePlayer(deleteTeamId, deleteJerseyNo);

                    System.out.println("Player deleted successfully");
                    break;

                case 7:
                    List<Team> teams = service.findAllTeams();

                    for (Team t : teams) {
                        System.out.println("\nTeam: " + t.getName());

                        if (t.getPlayers().isEmpty()) {
                            System.out.println("No players");
                        } else {
                            for (Player p : t.getPlayers()) {
                                System.out.println(p);
                            }
                        }
                    }
                    break;

                case 0:
                    System.out.println("Auction closed");
                    break;

                default:
                    System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 0);

        sc.close();
    }
}
