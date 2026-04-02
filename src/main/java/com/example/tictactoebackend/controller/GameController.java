package com.example.tictactoebackend.controller;

import com.example.tictactoebackend.model.Game;
import com.example.tictactoebackend.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/game")
public class GameController {

    @Autowired
    private GameService service;

    // Create Game
    @PostMapping("/create")
    public Game create(@RequestParam String player){
        return service.createGame(player);
    }

    // Join Game
    @PostMapping("/join")
    public Game join(@RequestParam String gameId, @RequestParam String player){
        return service.joinGame(gameId, player);
    }

    // Make Move
    @PostMapping("/move")
    public Game move(@RequestParam String gameId,
                     @RequestParam int row,
                     @RequestParam int col){
        return service.makeMove(gameId, row, col);
    }

    // Get Game State
    @GetMapping("/{id}")
    public Game getGame(@PathVariable String id){
        return service.getGame(id);
    }
}
