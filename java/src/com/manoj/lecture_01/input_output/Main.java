package com.manoj.lecture_01.input_output;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        using scanner classs to get inputs
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your Name : ");
        String name = input.nextLine();

        System.out.println("Hello "+name);
    }
}
