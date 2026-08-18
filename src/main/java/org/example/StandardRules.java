package org.example;

public class StandardRules extends Rules {

    @Override
    public boolean isValidMove(int pos, int diceValue, int boardSize) {
        return pos + diceValue <= boardSize;
    }

    @Override
    public int calcNewPos(int pos, int diceValue, Board board) {
        int newPos = pos + diceValue;
        BoardEntity entity = board.getEntity(newPos);
        return entity != null ? entity.getEnd() : newPos;
    }

    @Override
    public boolean checkWin(int pos, int boardSize) {
        return pos == boardSize;
    }
}
