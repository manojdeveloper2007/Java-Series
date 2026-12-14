package com.manoj.lecture_02.assigments;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter Nth Fibonacci Number : ");
//        int n = sc.nextInt();

        int a = 0;
        int b = 1;
//
//        if (n == 0) {
//            System.out.println("Nth fibonacci number is "+a);
//        }
//
//        else if (n == 1) {
//            System.out.println("Nth fibonacci number is "+b);
//        }

        for (int i = 0;i < 10;i++) {
            System.out.println(a);
            int temp = b;
            b = b + a;
            a = temp;
        }

//        System.out.println("Nth fibonacci number is "+a);
    }
}
