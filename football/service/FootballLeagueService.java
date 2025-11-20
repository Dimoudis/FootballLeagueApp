package com.example.football.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.football.model.Player;
import com.example.football.model.Team;

/*
 * Service class that holds all teams and players
 * and provides methods to get top players based on goals, assists, tackles, or overall.
 */
@Service
public class FootballLeagueService {

    private List<Team> teams = new ArrayList<>();

    // Set the list of teams (called from configuration)
    // adds in the service all the data
    public void setTeams(List<Team> teams) {
        this.teams = teams;
    }

    // get top goal scorers
    public List<Player> getTopGoalScorers() {
        //calling helper method to get allPlayers list
        List<Player> allPlayers = getAllPlayers();
        //sorting the list
        allPlayers.sort(Comparator.comparingInt(p -> -p.getStats().getGoals())); 
        return allPlayers;
    }

    // get top assist providers
    public List<Player> getTopAssists() {
        List<Player> allPlayers = getAllPlayers();
        allPlayers.sort(Comparator.comparingInt(p -> -p.getStats().getAssists())); 
        return allPlayers;
    }

    // get top defenders (by tackles)
    public List<Player> getTopDefenders() {
        List<Player> allPlayers = getAllPlayers();
        allPlayers.sort(Comparator.comparingInt(p -> -p.getStats().getTackles())); 
        return allPlayers;
    }

    // get top overall players (goals + assists + tackles)
    public List<Player> getTopPlayers() {
        List<Player> allPlayers = getAllPlayers();
        allPlayers.sort(Comparator.comparingInt(p -> -p.getStats().getOverall())); 
        return allPlayers;
    }

    // helper method to get all players from all teams
    private List<Player> getAllPlayers() {
        //creates new list allPlayers
        List<Player> allPlayers = new ArrayList<>();
        //for every team, it adds all players
        for (Team t : teams) {
            //list with all players
            allPlayers.addAll(t.getPlayers()); //use addAll instead of add, to add all elements
        }
        return allPlayers;
    }
}
