package com.manoj.lecture_03.switchCase;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        switch case --> finding day
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the day : ");
        int day = sc.nextInt();

        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekdays");
                switch (day) {
                    case 1 -> System.out.println("Monday");
                    case 2 -> System.out.println("Tuesday");
                    case 3 -> System.out.println("Wednesday");
                    case 4 -> System.out.println("Thursday");
                    case 5 -> System.out.println("Friday");
                }
                break;

            case 6:
            case 7:
                System.out.println("Weekends");
                switch(day) {
                    case 6 -> System.out.println("Saturday");
                    case 7 -> System.out.println("Sunday");
                }
                break;

            default:
                System.out.println("There is no day");
        }
    }
}
