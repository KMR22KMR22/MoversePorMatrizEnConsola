package com.kevin;

public class Painter {

    private Scenary scenary;

    public Painter(Scenary scenary){
        this.scenary = scenary;
    }

    public void paintGround(){
        String[][] ground = scenary.getGround();

        for(int i=0; i<ground.length; i++){
            for(int j=0; j<ground[0].length; j++){
                if(scenary.getCurrentPosition()[0] == i && scenary.getCurrentPosition()[1] == j){
                    ground[i][j] = "|";
                }else{
                    ground[i][j] = "="; 
                }
            }
        }

        
    }

    public void showGround(){
        for(int i=0; i<scenary.getGround().length; i++){
            for(int j=0; j<scenary.getGround()[0].length; j++){
                System.out.print(scenary.getGround()[i][j] + " ");
            }
            System.out.println();
        }
    }
}
