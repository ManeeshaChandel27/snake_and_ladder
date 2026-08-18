package org.example;

import java.util.Random;

public abstract class SetupStrategy {

    public abstract void setupBoard(Board board);

    protected static void placeRandomEntities(Board board, int count, boolean isLadder, Random random) {
        int size = board.getSize();
        int placed = 0;
        int attempts = 0;
        while (placed < count && attempts < count * 20) {
            attempts++;
            int start = 1 + random.nextInt(size - 1);
            if (!board.canAddEntity(start)) {
                continue;
            }
            int end = isLadder
                    ? start + 1 + random.nextInt(size - start)
                    : 1 + random.nextInt(start);
            if (end == start) {
                continue;
            }
            board.addBoardEntity(isLadder ? new Ladder(start, end) : new Snake(start, end));
            placed++;
        }
    }
}
