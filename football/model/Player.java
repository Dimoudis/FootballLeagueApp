package com.example.football.model;

/*
 * Each player belongs to a team and has statistics.
 */
public class Player {
    private String name;
    private Statistics stats;

    public Player() {}

    // full constructor
    public Player(String name, Statistics stats) {
        this.name = name;
        this.stats = stats;
    }

    // getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Statistics getStats() { return stats; }
    public void setStats(Statistics stats) { this.stats = stats; }
}
