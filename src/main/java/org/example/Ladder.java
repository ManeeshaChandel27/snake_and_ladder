package org.example;

public class Ladder extends BoardEntity {

    public Ladder(int start, int end) {
        super(start, end);
        if (end <= start) {
            throw new IllegalArgumentException("Ladder must move a player up the board");
        }
    }

    @Override
    public void display() {
        System.out.printf("Ladder: %d -> %d%n", start, end);
    }
}
