package com.example.football.model;

/*
 * Each player has goals, assists, and tackles.
 */
public class Statistics {
    private int goals;
    private int assists;
    private int tackles;

    public Statistics() {}

    // full constructor
    public Statistics(int goals, int assists, int tackles) {
        this.goals = goals;
        this.assists = assists;
        this.tackles = tackles;
    }

    // getters and setters
    public int getGoals() { return goals; }
    public void setGoals(int goals) { this.goals = goals; }

    public int getAssists() { return assists; }
    public void setAssists(int assists) { this.assists = assists; }

    public int getTackles() { return tackles; }
    public void setTackles(int tackles) { this.tackles = tackles; }

    // calculate overall rating
    public int getOverall() {
        return goals + assists + tackles;
    }
}
