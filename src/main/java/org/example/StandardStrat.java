package org.example;

public class StandardStrat extends SetupStrategy {
    private static final int[][] LADDERS = {{1, 38}, {4, 14}, {9, 31}, {21, 42}, {28, 84}, {51, 67}, {71, 91}, {80, 100}};
    private static final int[][] SNAKES = {{17, 7}, {54, 34}, {62, 19}, {64, 60}, {87, 24}, {93, 73}, {95, 75}, {98, 79}};

    @Override
    public void setupBoard(Board board) {
        for (int[] ladder : LADDERS) {
            if (board.canAddEntity(ladder[0])) {
                board.addBoardEntity(new Ladder(ladder[0], ladder[1]));
            }
        }
        for (int[] snake : SNAKES) {
            if (board.canAddEntity(snake[0])) {
                board.addBoardEntity(new Snake(snake[0], snake[1]));
            }
        }
    }
}
