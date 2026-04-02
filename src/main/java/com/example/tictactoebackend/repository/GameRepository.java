package com.example.tictactoebackend.repository;

import com.example.tictactoebackend.model.Game;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GameRepository extends MongoRepository<Game, String> {
}