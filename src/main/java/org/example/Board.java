package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {
    private final int size;
    private final List<BoardEntity> entityList;
    private final Map<Integer, BoardEntity> entities;

    public Board(int size) {
        this.size = size;
        this.entityList = new ArrayList<>();
        this.entities = new HashMap<>();
    }

    public int getSize() {
        return size;
    }

    public boolean canAddEntity(int pos) {
        return pos > 0 && pos < size && !entities.containsKey(pos);
    }

    public void addBoardEntity(BoardEntity entity) {
        entityList.add(entity);
        entities.put(entity.getStart(), entity);
    }

    public BoardEntity getEntity(int pos) {
        return entities.get(pos);
    }

    public void setupBoard(SetupStrategy strategy) {
        strategy.setupBoard(this);
    }

    public void display() {
        System.out.println("Board size: " + size);
        for (BoardEntity entity : entityList) {
            entity.display();
        }
    }
}
