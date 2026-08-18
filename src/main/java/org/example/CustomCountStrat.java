package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CustomCountStrat extends SetupStrategy {
    private final int snakes;
    private final int ladders;
    private final boolean randomPos;
    private final List<int[]> snakePos = new ArrayList<>();
    private final List<int[]> ladderPos = new ArrayList<>();
    private final Random random = new Random();

    public CustomCountStrat(int snakes, int ladders, boolean randomPos) {
        this.snakes = snakes;
        this.ladders = ladders;
        this.randomPos = randomPos;
    }

    public void addSnakePos(int start, int end) {
        snakePos.add(new int[]{start, end});
    }

    public void addLadderPos(int start, int end) {
        ladderPos.add(new int[]{start, end});
    }

    @Override
    public void setupBoard(Board board) {
        if (randomPos) {
            placeRandomEntities(board, ladders, true, random);
            placeRandomEntities(board, snakes, false, random);
            return;
        }

        for (int[] pos : ladderPos) {
            if (board.canAddEntity(pos[0])) {
                board.addBoardEntity(new Ladder(pos[0], pos[1]));
            }
        }
        for (int[] pos : snakePos) {
            if (board.canAddEntity(pos[0])) {
                board.addBoardEntity(new Snake(pos[0], pos[1]));
            }
        }
    }
}
