package com.example.maven3;

public class App {
    public static void main(String[] args) {
        App app = new App();
        System.out.println("Hello, Maven!");
        System.out.println("Sum of 5 and 3 is: " + app.add(5, 3));
    }

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }
}
