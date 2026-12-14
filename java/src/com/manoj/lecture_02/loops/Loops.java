package com.manoj.lecture_02.loops;

public class Loops {
    public static void main(String[] args) {
//        for - loop
        /*
            Syntax
                for (initialization ; condition ; increment / decrement) {

                }
         */

//        print 1 to 10
        for (int i = 1;i <= 10;i++) {
            System.out.println(i);
        }

        /*
            while loop - syntax

            initialization
            while (condition) {
                increment/decrement
            }
         */

//        print 10 to 1 in reverse
        int i = 10;

        while (i >= 1) {
            System.out.println(i);
            i--;
        }

//        do - while loop --> it executed atleast once
        int j = 1;
        do {
            System.out.println("Hello "+j);
            j++;
        }while (j <= 10);
    }
}
