package com.kevin;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Character c = new Character(0, 0);
        Scene s = new Scene(c, 5);
        Painter p = new Painter(s.getLength(), c);

        p.paintGround();
        p.showGround();

        Scanner sc = new Scanner(System.in);

        String mov = "";

        while (true) {
            System.out.println("Muevete con (a,w,s,d) o presiona p para salir");

            mov = sc.nextLine();

            if (mov.equals("w")) {
                s.moveUp();
            } else if (mov.equals("s")) {
                s.moveDown();
            } else if (mov.equals("a")) {
                s.moveLeft();
            } else if (mov.equals("d")) {
                s.moveRight();
            }else if (mov.equals("p")) {
                break;
            }

            p.paintGround();
            p.showGround();
        }

        sc.close();

    }

}