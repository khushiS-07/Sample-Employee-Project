package com.example.mariogame.model;

public class GameStatus {
	
	private boolean gameRunning;
    private int enemiesLeft;

    public GameStatus(boolean gameRunning, int enemiesLeft) {
        this.gameRunning = gameRunning;
        this.enemiesLeft = enemiesLeft;
    }

    public boolean isGameRunning() { 
    		return gameRunning; 
    	}
    
    public int getEnemiesLeft() { 
    		return enemiesLeft; 
    	}

}
