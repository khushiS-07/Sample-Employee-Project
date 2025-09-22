package com.example.mariogame.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.mariogame.model.GameStatus;
import com.example.mariogame.model.Player;
import com.example.mariogame.model.Position;


@Service
public class MarioServiceImpli implements MarioService{
	
	private Player player = new Player("Mario");
    private List<String> enemies = new ArrayList<String>();
    private boolean gameRunning = false;

    
    public MarioServiceImpli() {
        resetEnemies();
    }

    private void resetEnemies() {
        enemies.clear();
        enemies.add("Goomba");
        enemies.add("Koopa");
        enemies.add("Bowser");
    }
    
    
	@Override
	public String startGame() {
		gameRunning = true;
		player.setCoins(0);
		player.setX(0);
		player.setY(0);
		resetEnemies();
		return "Game Started......";
	}

	@Override
	public String endGame() {
		gameRunning = false;
		return "Game Over..........";
	}

	@Override
	public Player getPlayer() {
		return player;
	}

	@Override
	public List<String> getEnemies() {
		return enemies;
	}

	@Override
	public int getCoins() {
		return player.getCoins();
	}

	@Override
	public GameStatus getStatus() {
		return new GameStatus(gameRunning, enemies.size());
	}

	@Override
	public Position getPosition() {
		return new Position(player.getX(), player.getY());
	}

	@Override
	public String addCoin() {
		player.setCoins(getCoins() + 1);
		return "Your Collection Of Points " + player.getCoins();
	}



	@Override
	public String deleteEnemy(String name) {
		boolean removed = false;
		for(int i = 0; i < enemies.size(); i++) {
			if(enemies.get(i).equalsIgnoreCase(name)) {
				enemies.remove(i);
				removed = true;
				break;
			}
		}
		if(removed) {
			return name + " You defeted!";
		}
		else {
			return name + " not found!";
		}
	}

	
	@Override
	public Position moveUp() {
		player.setY(player.getY() + 1 );
		return getPosition();
	}

	@Override
	public Position moveDown() {
		player.setY(player.getY() - 1);
		return getPosition();
	}

	@Override
	public Position moveLeft() {
		player.setX(player.getX() - 1);
		return getPosition();
	}

	@Override
	public Position moveRight() {
		player.setX(player.getX() + 1);
		return getPosition();
	}
	

}
