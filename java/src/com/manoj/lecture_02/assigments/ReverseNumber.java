package com.manoj.lecture_02.assigments;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int number = sc.nextInt();
        int reverse = 0;

        while (number > 0) {
            int remainder = number % 10;
            number = number / 10;
            reverse = (reverse * 10) + remainder;
        }

        System.out.println("Reverse of the Number : "+reverse);
    }
}
