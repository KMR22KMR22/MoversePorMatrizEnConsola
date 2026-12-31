package com.kevin;

public class Painter {

    private final Scene scene;
    private final String[][] ground;

    public Painter(Scene s){
        scene = s;
        ground = new String[s.getLength()][s.getLength()];
    }


    public void paintGround(){
        Character character = scene.getCharacter();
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
