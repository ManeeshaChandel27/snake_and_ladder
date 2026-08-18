package org.example;

public class GameFactory {

    public Game createGame(int boardSize, int diceFaces, SetupStrategy setupStrategy) {
        Board board = new Board(boardSize);
        board.setupBoard(setupStrategy);
        Dice dice = new Dice(diceFaces);
        Rules rules = new StandardRules();
        return new Game(board, dice, rules);
    }
}
