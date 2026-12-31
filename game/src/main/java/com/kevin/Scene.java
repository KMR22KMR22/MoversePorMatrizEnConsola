package com.kevin;

import com.kevin.exception.InvalidPositionException;
import com.kevin.exception.NullParameterException;
import com.kevin.exception.TooSmallSceneException;

public class Scene {
    private final Character character;
    private final int sceneLength;

    public Scene(Character character, int sceneLength) {
        validate(character, sceneLength);
        this.sceneLength = sceneLength;
        this.character = character;
    }

    public boolean moveUp() {
        int[] currentPosition = character.getPosition();
        currentPosition[0] = currentPosition[0] - 1;
        return updatePosition(currentPosition);
    }

    

    public boolean moveDown() {
        int[] currentPosition = character.getPosition();
        currentPosition[0] = currentPosition[0] + 1;
        return updatePosition(currentPosition);
    }

    public boolean moveRight() {
        int[] currentPosition = character.getPosition();
        currentPosition[1] = currentPosition[1] + 1;
        return updatePosition(currentPosition);
    }

    public boolean moveLeft() {
        int[] currentPosition = character.getPosition();
        currentPosition[1] = currentPosition[1] - 1;
        return updatePosition(currentPosition);
    }

    public int getLength() {
        return sceneLength;
    }

    public Character getCharacter(){
        return character;
    }

    private boolean isValidMovement(int[] nextPosition) {
        if (nextPosition[0] < 0 ||
                nextPosition[0] >= sceneLength ||
                nextPosition[1] < 0 ||
                nextPosition[1] >= sceneLength) {
            return false;
        }
        return true;
    }

    private boolean updatePosition(int[] currentPosition) {
        if (isValidMovement(currentPosition)) {
            character.setPosition(currentPosition[0], currentPosition[1]);
            return true;
        }
        return false;
    }

    private void validate(Character c, int length) {
        if (c == null) {
            throw new NullParameterException("The character can not be null");
        }

        if (length < 3) {
            throw new TooSmallSceneException("The scene space should be at least 3");
        }

        int[] initialPosition = c.getPosition();

        if (initialPosition[0] < 0 ||
                initialPosition[0] >= length ||
                initialPosition[1] < 0 ||
                initialPosition[1] >= length) {
            
            throw new InvalidPositionException("Initial position not permitted");
        }
    }
}
