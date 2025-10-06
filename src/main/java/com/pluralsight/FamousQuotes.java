package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes {

    public static void main(String[] args) {

        String listOfQoute[] = {"Be yourself; everyone else is already taken.",
                "In the middle of difficulty lies opportunity.",
                "The only thing we have to fear is fear itself. — Franklin D. Roosevelt",
                "Do what you can, with what you have, where you are. — Theodore Roosevelt"};

        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter number between 1-10");
            System.out.println("Choice number of the quotes");

            int indexFromUser = scanner.nextInt();
            System.out.println(listOfQoute[indexFromUser-1]);

        } catch (Exception ex) {
            System.out.println("show me runtime error");

            //Scanner.close();
        }


    }
}

