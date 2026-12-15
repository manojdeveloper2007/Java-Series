package com.manoj.lecture_04.overloading;

public class Main {
    public static void main(String[] args) {
        System.out.println(sum(12,7));
        System.out.println(sum(10,9,10));
        System.out.println(sum(20.23f,10.09f));
    }

//    function overloading --> same name ,but different type of arguments and types
    public static int sum(int a , int b) {
        return a + b;
    }

    public static int sum(int a , int b , int c) {
        return a+b+c;
    }

    public static float sum(float a , float b) {
        return a + b;
    }
}
