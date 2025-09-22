package com.example.mariogame.model;

public class Player {
	
	private String name;
	private int coins;
	private int x;
	private int y;
	
	
	  public Player(String name) {
	        this.name = name;
	        this.coins = 0;
	        this.x = 0;
	        this.y = 0;
	  }


	  public String getName() {
		  return name;
	  }


	  public void setName(String name) {
		  this.name = name;
	  }


	  public int getCoins() {
		  return coins;
	  }


	  public void setCoins(int coins) {
		  this.coins = coins;
	  }


	  public int getX() {
		  return x;
	  }


	  public void setX(int x) {
		  this.x = x;
	  }


	  public int getY() {
		  return y;
	  }


	  public void setY(int y) {
		  this.y = y;
	  }
	  
	  
	  
	
	

}
