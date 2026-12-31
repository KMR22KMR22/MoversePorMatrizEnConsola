package com.kevin;

public class Scenary {
    private Character character;
    private String[][] ground;
    private int[] currentPosition;
    private int floorLength;

    public Scenary(Character character, int floorLength) {
        this.floorLength = floorLength;
        this.ground = new String[floorLength][floorLength];
        this.character = character;
        this.currentPosition = character.getPosition();
    }

    public void moveUp() {
        if (currentPosition[0] == 0) {
            System.out.println("no te puedes mover arriba");
        } else {
            currentPosition[0] = currentPosition[0] - 1;
            character.setPosition(currentPosition[0], currentPosition[1]);
        }

    }

    public void moveDown() {
        if (currentPosition[0] == floorLength - 1) {
            System.out.println("no te puedes mover abajo");
        } else {
            currentPosition[0] = currentPosition[0] + 1;
            character.setPosition(currentPosition[0], currentPosition[1]);
        }

    }

    public void moveRight() {
        if (currentPosition[1] == floorLength - 1) {
            System.out.println("no te puedes mover a la derecha");
        } else {
            currentPosition[1] = currentPosition[1] + 1;
            character.setPosition(currentPosition[0], currentPosition[1]);
        }

    }

    public void moveLeft() {
        if (currentPosition[1] == 0) {
            System.out.println("no te puedes mover a la izquierda");
        } else {
            currentPosition[1] = currentPosition[1] - 1;
            character.setPosition(currentPosition[0], currentPosition[1]);
        }

    }

    public String[][] getGround() {
        return this.ground;
    }

    public int[] getCurrentPosition() {
        return this.currentPosition;
    }
}
