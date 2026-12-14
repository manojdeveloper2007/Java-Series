package com.manoj.lecture_02.assigments;

import java.util.Scanner;

public class CheckUppercaseorLowerCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Character : ");
        char chr = sc.next().trim().charAt(0);

        if (chr >= 'a' && chr <= 'z') {
            System.out.println("The character is lowercase");
        }

        else if (chr >= 'A' && chr <= 'Z') {
            System.out.println("The character is uppercase");
        }

        else{
            System.out.println("The character is other special character");
        }
    }
}

