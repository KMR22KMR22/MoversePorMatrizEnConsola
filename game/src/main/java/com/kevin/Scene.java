package com.kevin;

import com.kevin.exception.InvalidPositionException;
import com.kevin.exception.NullParameterException;
import com.kevin.exception.TooSmallSceneException;

public class Scene {
    private final Character character;
    private final int sceneLength;

    public Scene(Character character, int length) {
        validate(character, length);
        sceneLength = length;
        this.character = character;
    }

    public boolean moveLeft() {
        int column = character.getPosition().getColumn();
        int newPosition = column - 1;
        return updateColumn(newPosition);
    }

    public boolean moveRight() {
        int column = character.getPosition().getColumn();
        int newPosition = column + 1;
        return updateColumn(newPosition);
    }

    public boolean moveDown() {
        int row = character.getPosition().getRow();
        int newPosition = row + 1;
        return updateRow(newPosition);
    }

    public boolean moveUp() {
        int row = character.getPosition().getRow();
        int newPosition = row - 1;
        return updateRow(newPosition);
    }

    public int getLength() {
        return sceneLength;
    }

    public Character getCharacter() {
        return character;
    }

    private boolean isValidMovement(int newPosition) {
        if (newPosition < 0 || newPosition >= sceneLength) {
            return false;
        }
        return true;
    }

    private boolean updateColumn(int newPosition) {
        if (isValidMovement(newPosition)) {
            character.getPosition().setColumn(newPosition);
            ;
            return true;
        }
        return false;
    }

    private boolean updateRow(int newPosition) {
        if (isValidMovement(newPosition)) {
            character.getPosition().setRow(newPosition);
            ;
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

        int row = c.getPosition().getRow();
        int column = c.getPosition().getColumn();

        if ((row < 0 || row >= length) ||
                (column < 0 || column >= length)) {

            throw new InvalidPositionException("Initial position not permitted");
        }
    }
}
