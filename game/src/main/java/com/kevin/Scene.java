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
        if (currentPosition[0] == 0) {
            System.out.println("no te puedes mover arriba");
        } else {
            currentPosition[0] = currentPosition[0] - 1;
            character.setPosition(currentPosition[0], currentPosition[1]);
        }

    }

    public void moveDown() {
        int[] currentPosition = character.getPosition();
        if (currentPosition[0] == sceneLength - 1) {
            System.out.println("no te puedes mover abajo");
        } else {
            currentPosition[0] = currentPosition[0] + 1;
            character.setPosition(currentPosition[0], currentPosition[1]);
        }

    }

    public void moveRight() {
        int[] currentPosition = character.getPosition();
        if (currentPosition[1] == sceneLength - 1) {
            System.out.println("no te puedes mover a la derecha");
        } else {
            currentPosition[1] = currentPosition[1] + 1;
            character.setPosition(currentPosition[0], currentPosition[1]);
        }

    }

    public void moveLeft() {
        int[] currentPosition = character.getPosition();
        if (currentPosition[1] == 0) {
            System.out.println("no te puedes mover a la izquierda");
        } else {
            currentPosition[1] = currentPosition[1] - 1;
            character.setPosition(currentPosition[0], currentPosition[1]);
        }

    }

    public int getLength(){
        return sceneLength;
    }

    private void validate(Character c, int sceneLenght){
        if (c == null) {
            throw new NullParameterException("The character can not be null");
        }

        if (sceneLenght < 3) {
            throw new TooSmallSceneException("The scene space should be at least 3");
        }
    }
}
