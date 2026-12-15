package com.manoj.lecture_04.shadowing;

public class Main {
    static int num = 10;
    public static void main(String[] args) {
        System.out.println(num);
        int num = 20;
        System.out.println(num);

        {
            System.out.println(num);
            num = 30;
            System.out.println(num);
            int age = 19;
            System.out.println(age);
        }
        int age = 24;
        System.out.println(age);
    }
}
