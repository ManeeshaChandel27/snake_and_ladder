package org.example;

public class Main {

    public static void main(String[] args) {
        GameFactory gameFactory = new GameFactory();
        Game game = gameFactory.createGame(100, 6, new StandardStrat());

        game.addObserver(new ConsoleNotifier());
        game.addPlayer(new Player(1, "Player 1"));
        game.addPlayer(new Player(2, "Player 2"));

        game.displayBoard();
        game.play();
    }
}
