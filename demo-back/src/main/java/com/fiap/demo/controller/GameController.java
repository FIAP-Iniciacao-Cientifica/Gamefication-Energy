package com.fiap.demo.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fiap.demo.model.GameState;
import com.fiap.demo.service.GameService;

@RestController
@RequestMapping("/api/game")
@CrossOrigin(origins = "*") // Apenas para o protótipo local
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/state")
    public GameState getState() {
        return gameService.getState();
    }

    @PostMapping("/start")
    public GameState start() {
        return gameService.start();
    }

    @PostMapping("/reset")
    public GameState reset() {
        return gameService.reset();
    }

    @PostMapping("/click/{team}")
    public GameState click(@PathVariable String team) {
        return gameService.registerClick(team);
    }
    
    @PostMapping("/answer/{team}/{choice}")
    public GameState answer(@PathVariable String team, @PathVariable String choice) {
        return gameService.answerQuestoes(team, choice);
    }
}