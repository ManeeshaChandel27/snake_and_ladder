package org.example;

public class Player {
    private final int id;
    private final String name;
    private int pos;
    private int score;

    public Player(int id, String name) {
        this.id = id;
        this.name = name;
        this.pos = 0;
        this.score = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPos() {
        return pos;
    }

    public void setPos(int pos) {
        this.pos = pos;
    }

    public int getScore() {
        return score;
    }

    public void incrementScore() {
        score++;
    }
}
