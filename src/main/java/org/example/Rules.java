package org.example;

public abstract class Rules {
    public abstract boolean isValidMove(int pos, int diceValue, int boardSize);

    public abstract int calcNewPos(int pos, int diceValue, Board board);

    public abstract boolean checkWin(int pos, int boardSize);
}
