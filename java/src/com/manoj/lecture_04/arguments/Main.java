package com.manoj.lecture_04.arguments;

public class Main {

//    with argument and with return type
    public static String greet(String name) {
        return "Hello "+name;
    }

//    with argument and without return type
    public static void message(String message){
        System.out.println("This is the Message "+ message);
    }

//    without argument and without return type
    public static void printHello() {
        System.out.println("hello buddy !");
    }

//    without argument and with return type
    public static int printAge() {
        return 19;
    }

    public static void main(String[] args) {
        System.out.println(greet("Manoj"));
        message("This is important");
        printHello();

        System.out.println("Age is "+printAge());
    }

}
