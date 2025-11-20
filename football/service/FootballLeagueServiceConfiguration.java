package com.example.football.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import com.example.football.model.Player;
import com.example.football.model.Statistics;
import com.example.football.model.Team;

/*
 * Configuration class that loads all football teams and players from the database
 * into the FootballLeagueService when the application starts.
 */
@Configuration
public class FootballLeagueServiceConfiguration implements CommandLineRunner {

    @Autowired
    private FootballLeagueService footballService; 

    @Override
    public void run(String... args) throws Exception {
        // Load data from the database and set it into the service
        footballService.setTeams(loadFromDB());
        System.out.println("DB loaded into FootballLeagueService!");
    }

    /*
     * Loads all teams and players from the database.
     * return List<Team> with players and statistics
     */
    private List<Team> loadFromDB() throws Exception {
        List<Team> teamList = new ArrayList<>();

        // JDBC connection setup
        String jdbcDriver = "com.mysql.cj.jdbc.Driver";
        String dbUrl = "jdbc:mysql://localhost:3306/football_league_db"; // db URL
        String username = "root";
        String password = "";

        Class.forName(jdbcDriver);
        Connection conn = DriverManager.getConnection(dbUrl, username, password);

        // Load all teams
        String queryTeams = "SELECT * FROM teams";
        Statement stTeams = conn.createStatement();
        ResultSet rsTeams = stTeams.executeQuery(queryTeams);

        while (rsTeams.next()) {
            String teamName = rsTeams.getString("name");
            String country = rsTeams.getString("country");
            teamList.add(new Team(teamName, country));

        }
        stTeams.close();

        // Load all players with their statistics
        String queryPlayers = "SELECT p.id, p.name, p.team_id, s.goals, s.assists, s.tackles " +
                "FROM players p JOIN statistics s ON p.id = s.player_id";
        Statement stPlayers = conn.createStatement();
        ResultSet rsPlayers = stPlayers.executeQuery(queryPlayers);

        while (rsPlayers.next()) {
            String playerName = rsPlayers.getString("name");
            int teamId = rsPlayers.getInt("team_id");
            int goals = rsPlayers.getInt("goals");
            int assists = rsPlayers.getInt("assists");
            int tackles = rsPlayers.getInt("tackles");

            // Create Statistics object
            Statistics stats = new Statistics(goals, assists, tackles);

            // Create Player object
            Player player = new Player(playerName, stats);

            // Find the correct team and add the player
            teamList.get(teamId - 1).addPlayer(player); // assuming team IDs start from 1
        }
        stPlayers.close();

        conn.close();

        return teamList;
    }
}
