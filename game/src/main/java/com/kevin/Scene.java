package com.kevin;

public class Scene {
    private Character character;
    private int floorLength;

    public Scene(Character character, int floorLength) {
        this.floorLength = floorLength;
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
        if (currentPosition[0] == floorLength - 1) {
            System.out.println("no te puedes mover abajo");
        } else {
            currentPosition[0] = currentPosition[0] + 1;
            character.setPosition(currentPosition[0], currentPosition[1]);
        }

    }

    public void moveRight() {
        int[] currentPosition = character.getPosition();
        if (currentPosition[1] == floorLength - 1) {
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
        return floorLength;
    }
}
