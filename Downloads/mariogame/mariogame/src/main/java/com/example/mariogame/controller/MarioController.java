package com.example.mariogame.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mariogame.model.GameStatus;
import com.example.mariogame.model.Player;
import com.example.mariogame.model.Position;
import com.example.mariogame.service.MarioService;


@RestController
@RequestMapping("/mario")
public class MarioController {
	
	@Autowired
	private MarioService marioService;
	
	
	// Get Request
	
	@GetMapping("/player")
	public Player getPlayer() {
		return marioService.getPlayer();
	}
	
	@GetMapping("/view-enemies")
	public List<String> enemies(){
		return marioService.getEnemies();
	}
	
	@GetMapping("/view-coins")
	public int coins() {
		return marioService.getCoins();
	}
	
	@GetMapping("/view-gamestatus")
	public GameStatus gameStatus() {
		return marioService.getStatus();
	}
	
	@GetMapping("/view-position")
	public Position position() {
		return marioService.getPosition();
	}
	
	
	//Post Request
	
	@PostMapping("/start")
	public String startGame() {
		return marioService.startGame();
	}
	
	@PostMapping("/add-coins")
	public String addCoins() {
		return marioService.addCoin();
	}
	
	@PostMapping("/up")
	public Position moveUp() {
		return marioService.moveUp();
	}

	@PostMapping("/down")
	public Position moveDown() {
		return marioService.moveDown();
	}
	
	@PostMapping("/left")
	public Position moveLeft() {
		return marioService.moveLeft();
	}
	
	@PostMapping("/right")
	public Position moveRight() {
		return marioService.moveRight();
	}
	
	
	
	// Delete Request
	
	@DeleteMapping("/delete-enemy/{name}")
	public String deleteEnemy(@PathVariable String name) {
		return marioService.deleteEnemy(name);
	}
	
	@DeleteMapping("/end-game")
	public String endGame() {
		return marioService.endGame();
	}
	
	
	
	
	
	
	
	
	
}
