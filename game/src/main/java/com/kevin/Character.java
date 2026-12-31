package com.kevin;

import com.kevin.exception.InvalidPositionException;

public class Character {
    private int y;
    private int x;

    public Character(int y, int x){
        validate(y, x);
        this.x = x;
        this.y = y;
    }

    public int[] getPosition(){
        return new int[]{y,x};
    }

    public void setPosition(int y, int x){
        validate(y, x);
        this.x = x;
        this.y = y;
    }

    private void validate(int y, int x){
        if (y < 0 || x < 0) {
            throw new InvalidPositionException("The position in both axis should be 0 or higher");
        }
    }
}
