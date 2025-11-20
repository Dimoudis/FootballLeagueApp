package com.example.football.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.football.model.Player;
import com.example.football.service.FootballLeagueService;

/**
 * REST Controller for Football League
 * Exposes endpoints to get top players statistics
 */
@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("/football") // base URL
public class FootballLeagueController {

    @Autowired
    private FootballLeagueService footballService; // inject service

    // get top goal scorers
    @GetMapping("/topGoalScorers")
    public List<Player> getTopGoalScorers() {
        return footballService.getTopGoalScorers();
    }

    // get top assisters
    @GetMapping("/topAssisters")
    public List<Player> getTopAssists() {
        return footballService.getTopAssists();
    }

    // get top tacklers
    @GetMapping("/topTacklers")
    public List<Player> getTopDefenders() {
        return footballService.getTopDefenders();
    }

    // get top overall players (sum of goals + assists + tackles)
    @GetMapping("/topPlayers")
    public List<Player> getTopPlayers() {
        return footballService.getTopPlayers();
    }
}
