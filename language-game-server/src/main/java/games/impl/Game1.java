package games.impl;

import games.Game;

import java.util.Scanner;

public class Game1 {

    boolean isRunning = false;

    public void start() {
        isRunning = true;
        Scanner userInput = new Scanner(System.in);
        while (isRunning) {
            System.out.printf("Hello. Welcome to the game");
        }
    }


}
