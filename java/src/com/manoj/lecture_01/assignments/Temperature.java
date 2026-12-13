package com.manoj.lecture_01.assignments;

import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        converts celcius into fahrenheit
        System.out.print("Enter celcius : ");
        float celcius = sc.nextFloat();

        float fahrenheit = (celcius * (9.0f / 5)) + 32;
        System.out.println("Fahrenheit : "+fahrenheit);
    }
}
