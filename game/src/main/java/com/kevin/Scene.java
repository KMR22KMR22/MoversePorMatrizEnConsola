package com.kevin;

import com.kevin.exception.NullParameterException;
import com.kevin.exception.TooSmallSceneException;

public class Scene {
    private Character character;
    private int sceneLength;

    public Scene(Character character, int sceneLenght) {
        validate(character, sceneLenght);
        this.sceneLength = sceneLenght;
        this.character = character;
    }

    public void moveUp() {
        int[] currentPosition = character.getPosition();
        currentPosition[0] = currentPosition[0] - 1;
        boolean validMovement = isValidMovement(currentPosition);
        if (validMovement) {
            character.setPosition(currentPosition[0], currentPosition[1]);
        }
    }

    public void moveDown() {
        int[] currentPosition = character.getPosition();
        currentPosition[0] = currentPosition[0] + 1;
        boolean validMovement = isValidMovement(currentPosition);
        if (validMovement) {
            character.setPosition(currentPosition[0], currentPosition[1]);
        }
    }

    public void moveRight() {
        int[] currentPosition = character.getPosition();
        currentPosition[1] = currentPosition[1] + 1;
        boolean validMovement = isValidMovement(currentPosition);
        if (validMovement) {
            character.setPosition(currentPosition[0], currentPosition[1]);
        }
    }

    public void moveLeft() {
        int[] currentPosition = character.getPosition();
        currentPosition[1] = currentPosition[1] - 1;
        boolean validMovement = isValidMovement(currentPosition);
        if (validMovement) {
            character.setPosition(currentPosition[0], currentPosition[1]);
        }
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
            System.out.println("Movimiento invalido");
            return false;
        }
        return true;
    }

    private void validate(Character c, int sceneLenght) {
        if (c == null) {
            throw new NullParameterException("The character can not be null");
        }

        if (sceneLenght < 3) {
            throw new TooSmallSceneException("The scene space should be at least 3");
        }
    }
}
