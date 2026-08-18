package org.example;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Game {
    private final Board board;
    private final Dice dice;
    private final Deque<Player> players;
    private final Rules rules;
    private final List<IObserver> observers;
    private boolean gameOver;

    public Game(Board board, Dice dice, Rules rules) {
        this.board = board;
        this.dice = dice;
        this.rules = rules;
        this.players = new ArrayDeque<>();
        this.observers = new ArrayList<>();
        this.gameOver = false;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void addObserver(IObserver observer) {
        observers.add(observer);
    }

    public void notify(String message) {
        for (IObserver observer : observers) {
            observer.update(message);
        }
    }

    public void displayBoard() {
        board.display();
    }

    public void play() {
        if (players.size() < 2) {
            throw new IllegalStateException("At least 2 players are required to start the game");
        }

        while (!gameOver) {
            Player current = players.poll();
            int diceValue = dice.roll();
            System.out.printf("%s (at %d) rolled a %d%n", current.getName(), current.getPos(), diceValue);

            if (!rules.isValidMove(current.getPos(), diceValue, board.getSize())) {
                System.out.println(current.getName() + " needs an exact roll to finish, turn skipped.");
                players.add(current);
                continue;
            }

            int rolledPos = current.getPos() + diceValue;
            int newPos = rules.calcNewPos(current.getPos(), diceValue, board);
            if (newPos != rolledPos) {
                notify(current.getName() + (newPos > rolledPos
                        ? " climbed a ladder from " + rolledPos + " to " + newPos + "!"
                        : " was bitten by a snake from " + rolledPos + " to " + newPos + "!"));
            }
            current.setPos(newPos);

            if (rules.checkWin(current.getPos(), board.getSize())) {
                current.incrementScore();
                notify(current.getName() + " wins the game!");
                gameOver = true;
            } else {
                players.add(current);
            }
        }
    }
}
