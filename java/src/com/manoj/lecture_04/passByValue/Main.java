package com.manoj.lecture_04.passByValue;

class Human {
    String name;
}

public class Main {
    public static void main(String[] args) {
        int a = 19;
        int b = 7;
        System.out.println("Before Swapping : "+a+" "+b);

//        it does not swap , because primitive are pass it value,it creates a new copy with that same value
        swapNumbers(a , b);
        System.out.println("After Swapping : "+a+" "+b);

//        pass by value using objects
        Human obj = new Human();
        obj.name = "Manoj";

        System.out.println("Main function : "+obj.name);
        changeObjectName(obj);

//        after change name
        System.out.println("After swap function : "+obj.name);

//        because it points to same reference,so it affects both reference of the objects

//        using string
        String motherName = "Vimala";
        changeName(motherName);
        System.out.println(motherName);
    }

    public static void swapNumbers(int a , int b) {
        int temp = a;
        a = b;
        b = temp;
    }

    public static void changeObjectName(Human obj) {
        obj.name = "Dhoni";
    }

    static void changeName(String name) {
        name = 'K' + name.substring(1);
    }
}
