package com.kevin;

public class Character {
    private int y;
    private int x;

    public Character(int y, int x){
        this.x = x;
        this.y = y;
    }

    public int[] getPosition(){
        return new int[]{x,y};
    }

    public void setPosition(int y, int x){
        this.x = x;
        this.y = y;
    }
}
