package com.emc;

public class App {
    public static String greeting() {
        return "Hello EMC Students, welcome to the world of CI/CD";
    }

    public static void main(String[] args) {
        System.out.println(greeting());
        System.out.println("Built with Maven and automated using Jenkins + GitHub.");
    }
}
