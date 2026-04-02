package com.example.tictactoebackend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "games")
@Data
public class Game {
    @Id
    private String id;

    private String playerX;
    private String playerO;

    private char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    private String currentTurn = "X";
    private String winner = null;
}