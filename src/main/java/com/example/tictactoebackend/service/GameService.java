package com.example.tictactoebackend.service;

import com.example.tictactoebackend.model.Game;
import com.example.tictactoebackend.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GameService {

    @Autowired
    private GameRepository repo;

    // Create Game
    public Game createGame(String player){
        Game game = new Game();
        game.setPlayerX(player);
        return repo.save(game);
    }

    // Join Game
    public Game joinGame(String gameId, String player){
        Game game = repo.findById(gameId).orElseThrow();
        game.setPlayerO(player);
        return repo.save(game);
    }

    // Make Move
    public Game makeMove(String gameId, int row, int col){
        Game game = repo.findById(gameId).orElseThrow();

        if(game.getWinner() != null) return game;

        char symbol = game.getCurrentTurn().charAt(0);

        if(game.getBoard()[row][col] == '-'){
            game.getBoard()[row][col] = symbol;

            // Switch turn
            game.setCurrentTurn(symbol == 'X' ? "O" : "X");

            // Check winner
            if(checkWinner(game.getBoard(), symbol)){
                game.setWinner(String.valueOf(symbol));
            }
        }

        return repo.save(game);
    }

    // Winner Logic
    private boolean checkWinner(char[][] b, char s){
        for(int i=0;i<3;i++){
            if(b[i][0]==s && b[i][1]==s && b[i][2]==s) return true;
            if(b[0][i]==s && b[1][i]==s && b[2][i]==s) return true;
        }
        if(b[0][0]==s && b[1][1]==s && b[2][2]==s) return true;
        if(b[0][2]==s && b[1][1]==s && b[2][0]==s) return true;

        return false;
    }
    public Game getGame(String id){
        return repo.findById(id).orElseThrow();
    }


}