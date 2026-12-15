package com.manoj.lecture_04.problems;

public class Armstrong {

    public static boolean isArmstrong(int number) {
        int original = number;
        int result = 0;
        while (number > 0) {
            int remainder = number % 10;
            result = result + (remainder * remainder * remainder);
            number /= 10;
        }

        return original == result;
    }

    public static void main(String[] args) {
        System.out.println(isArmstrong(122));
    }
}
