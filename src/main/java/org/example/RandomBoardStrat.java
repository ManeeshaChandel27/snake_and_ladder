package org.example;

import java.util.Random;

public class RandomBoardStrat extends SetupStrategy {
    private final Difficulty difficulty;
    private final Random random = new Random();

    public RandomBoardStrat(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    @Override
    public void setupBoard(Board board) {
        int total = switch (difficulty) {
            case EASY -> 6;
            case MEDIUM -> 10;
            case HARD -> 14;
        };
        int ladders = difficulty == Difficulty.EASY ? total * 2 / 3 : total / 2;
        int snakes = total - ladders;

        placeRandomEntities(board, ladders, true, random);
        placeRandomEntities(board, snakes, false, random);
    }
}
