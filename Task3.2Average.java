//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 3
//TASK 3.2: Average.

import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter score 1: ");
        double s1 = input.nextDouble();
        System.out.print("Enter score 2: ");
        double s2 = input.nextDouble();
        System.out.print("Enter score 3: ");
        double s3 = input.nextDouble();
        system.out.print("Enter score 4: ");
        double s4 = input.nextDouble();

        double average = (s1 + s2 + s3 + s4) / 4;

        System.out.println("Average: " + String.format("%.1f", average));

        input.close();
    }
}