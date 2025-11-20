package com.example.football.model;

import java.util.ArrayList;
import java.util.List;

/*
 * Each team has a name, country, and a list of players.
 */
public class Team {
    private String name;
    private String country;
    private List<Player> players = new ArrayList<>();

    public Team() {}

    // constructor without players
    public Team(String name, String country) {
        this.name = name;
        this.country = country;
    }

    // full constructor 
    public Team(String name, String country, List<Player> players) {
        this.name = name;
        this.country = country;
        this.players = players;
    }

    // getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public List<Player> getPlayers() { return players; }
    public void setPlayers(List<Player> players) { this.players = players; }

    // add a player to the team
    public void addPlayer(Player player) {
        players.add(player);
    }
}
