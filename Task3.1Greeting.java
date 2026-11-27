//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 3
//TASK 3.1: Greeting.

import java.util.Scanner;

public class Greeting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String first = input.next();

        System.out.print("Enter last name: ");
        String last = input.next();

        System.out.println("Welcome, " + last + ", " + first + " " + middle);

        input.close();
    }
}