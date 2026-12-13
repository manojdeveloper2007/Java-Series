package com.manoj.lecture_01.typeCasting;

public class Main {
    public static void main(String[] args) {
//        type coversion ---> automaically converts
        int num1 = 1200;
        float num2 = num1;

        System.out.println(num2);

//        type casting ---> explicitly mention type to converts
        int num3 = 270;
        byte num4 = (byte)(num3);

        System.out.println(num4);       // byte range is 256 , so if the valu is high ,it modulo 256 by that number

//        arithmetic operations ---> it automatically promotes

        float result = (num1 * num2) + (num1 / num2);
        System.out.println((num1 * num2) + " " + (num1 / num2));
        System.out.println(result);
    }
}
