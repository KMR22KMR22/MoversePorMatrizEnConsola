package com.kevin;

public class Scenary {
    private Character character;
    private String[][] ground;
    private int[] currentPosition;

    public Scenary(Character character, int floorLength) {
        this.ground = new String[floorLength][floorLength];
        this.character = character;
        this.currentPosition = character.getPosition();
    }

    public void moveUp() {
        currentPosition[0] = currentPosition[0]-1;
        character.setPosition(currentPosition[0], currentPosition[1]);
    }

    public void moveDown() {
        currentPosition[0] = currentPosition[0]+1;
        character.setPosition(currentPosition[0], currentPosition[1]);
    }

    public void moveRight() {
        currentPosition[1] = currentPosition[1]+1;
        character.setPosition(currentPosition[0], currentPosition[1]);
    }

    public void moveLeft() {
        currentPosition[1] = currentPosition[1]-1;
        character.setPosition(currentPosition[0], currentPosition[1]);
    }

    public String[][] getGround() {
        return this.ground;
    }

    public int[] getCurrentPosition(){
        return this.currentPosition;
    }
}
