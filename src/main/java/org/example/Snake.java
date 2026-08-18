package org.example;

public class Snake extends BoardEntity {

    public Snake(int start, int end) {
        super(start, end);
        if (end >= start) {
            throw new IllegalArgumentException("Snake must move a player down the board");
        }
    }

    @Override
    public void display() {
        System.out.printf("Snake: %d -> %d%n", start, end);
    }
}
