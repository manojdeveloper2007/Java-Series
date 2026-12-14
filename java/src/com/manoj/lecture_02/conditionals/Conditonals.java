package com.manoj.lecture_02.conditionals;

import java.util.Scanner;

public class Conditonals {
    public static void main(String[] args) {
//        check the maximum of three numbers
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number 1 : ");
        int num1 = sc.nextInt();

        System.out.print("Enter Number 2 : ");
        int num2 = sc.nextInt();

        System.out.print("Enter Number 3 : ");
        int num3 = sc.nextInt();

        int max = Integer.MIN_VALUE;

        if (num1 > num2) {
            if (num1 > num3) {
                max = num1;
            }

            else {
                max = num3;
            }
        }

        else {
            if (num2 > num3) {
                max = num2;
            }

            else {
                max = num3;
            }
        }

        System.out.println("Maximum Number is "+max);
    }
}
