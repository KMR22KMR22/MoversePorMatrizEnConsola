package com.kevin;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Character c = new Character(0, 0);
        Scenary s = new Scenary(c, 5);
        Painter p = new Painter(s);

        p.paintGround();
        p.showGround();

        Scanner sc = new Scanner(System.in);

        String mov = "";

        while (!mov.equals("p")) {
            System.out.println("Muevete con (A,W,S,D)");

            mov = sc.nextLine();

            if (mov.equals("w")) {
                s.moveUp();
            } else if (mov.equals("s")) {
                s.moveDown();
            } else if (mov.equals("a")) {
                s.moveLeft();
            } else if (mov.equals("d")) {
                s.moveRight();
                
            }

            p.paintGround();
            p.showGround();
        }

    }

}