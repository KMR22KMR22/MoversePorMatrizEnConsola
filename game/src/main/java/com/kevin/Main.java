package com.kevin;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Character character = new Character(0, 0);
        Scene scene = new Scene(character, 5);
        Painter painter = new Painter(scene);

        painter.paintGround();
        painter.showGround();

        Scanner sc = new Scanner(System.in);

        String mov = "";

        while (true) {
            System.out.println("Muevete con (a,w,s,d) o presiona p para salir");

            mov = sc.nextLine();

            if (mov.equals("w")) {
                scene.moveUp();
            } else if (mov.equals("s")) {
                scene.moveDown();
            } else if (mov.equals("a")) {
                scene.moveLeft();
            } else if (mov.equals("d")) {
                scene.moveRight();
            }else if (mov.equals("p")) {
                break;
            }

            painter.paintGround();
            painter.showGround();
        }

        sc.close();

    }

}