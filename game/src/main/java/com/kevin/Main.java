package com.kevin;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Position position = new Position(0, 0);
        Character character = new Character(position);
        Scene scene = new Scene(character, 5);
        Painter painter = new Painter(scene);

        painter.paintGround();
        painter.showGround();

        Scanner sc = new Scanner(System.in);

        String mov;

        while (true) {
            System.out.println("Move with (a,w,s,d) or press p to exit");

            mov = sc.nextLine().toLowerCase();

            if (mov.equals("w")) {
                if (!scene.moveUp()) {
                    alertInvalidMovement();
                }
            } else if (mov.equals("s")) {
                if (!scene.moveDown()) {
                    alertInvalidMovement();
                }
            } else if (mov.equals("a")) {
                if (!scene.moveLeft()) {
                    alertInvalidMovement();
                }
            } else if (mov.equals("d")) {
                if (!scene.moveRight()) {
                    alertInvalidMovement();
                }
            }else if (mov.equals("p")) {
                break;
            }else{
                System.out.println("Invalid key");
            }

            painter.paintGround();
            painter.showGround();
        }

        sc.close();

    }

    private static void alertInvalidMovement(){
        System.out.println("Invalid movement");
    }

}