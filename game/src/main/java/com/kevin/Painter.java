package com.kevin;

import com.kevin.exception.NullParameterException;
import com.kevin.exception.TooSmallSceneException;

public class Painter {

    private Character character;
    private String[][] ground;

    public Painter(int sceneLenght, Character character){
        validator(sceneLenght, character);
        ground = new String[sceneLenght][sceneLenght];
        this.character = character;
    }


    public void paintGround(){
        int[] position = character.getPosition();

        for(int i=0; i<ground.length; i++){
            for(int j=0; j<ground[0].length; j++){
                if(position[0] == i && position[1] == j){
                    ground[i][j] = "|";
                }else{
                    ground[i][j] = "="; 
                }
            }
        }

        
    }

    public void showGround(){
        for(int i=0; i<ground.length; i++){
            for(int j=0; j<ground[0].length; j++){
                System.out.print(ground[i][j] + " ");
            }
            System.out.println();
        }
    }

    private void validator(int sceneLength, Character character){
        if (sceneLength <3) {
            throw new TooSmallSceneException("The scene space should be at least 3");
        }

        if (character == null) {
            throw new NullParameterException("The character parameter can not be null");
        }
    }
}
