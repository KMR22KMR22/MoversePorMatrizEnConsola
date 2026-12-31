package com.kevin;

public class Painter {

    private Character character;
    private String[][] ground;

    public Painter(int SceneLenght, Character character){
        ground = new String[SceneLenght][SceneLenght];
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
}
