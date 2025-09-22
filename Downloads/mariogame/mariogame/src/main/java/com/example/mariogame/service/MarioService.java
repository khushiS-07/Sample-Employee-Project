package com.example.mariogame.service;

import com.example.mariogame.model.GameStatus;
import com.example.mariogame.model.Player;
import com.example.mariogame.model.Position;

import java.util.List;

public interface MarioService {

    // Game controls
    String startGame();
    String endGame();

    // Information getters
    Player getPlayer();
    List<String> getEnemies();
    int getCoins();
    GameStatus getStatus();
    Position getPosition();

    // Player actions
    String addCoin();
    
    String deleteEnemy(String name);

    // Simple directional moves
    Position moveUp();
    Position moveDown();
    Position moveLeft();
    Position moveRight();
}
