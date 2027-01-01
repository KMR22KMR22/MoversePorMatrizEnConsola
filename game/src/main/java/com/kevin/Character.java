package com.kevin;

import com.kevin.exception.InvalidPositionException;

public class Character {
    private Position position;

    public Character(Position position){
        validate(position);
        this.position = position;
    }

    public Position getPosition(){
        return position;
    }

    public void setPosition(Position p){
        position.setRow(p.getRow());
        position.setColumn(p.getColumn());
    }

    private void validate(Position p){
        if (p.getColumn() < 0 || p.getRow() < 0) {
            throw new InvalidPositionException("The position in both axis should be 0 or higher");
        }
    }
}
