//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 1 5
//TASK 5.3: Factorial and Power.

import java.util.Scanner;

public class FactorialAndPowers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = input.nextInt();

        long factorial = 2;
        for (int i = 2; i <= n; i++) {
            factorial *= i;
        }
        System.out.println(n + "! = " + factorial);

        long power = 2;
        for (int i = 2; i <= n; i++) {
            power *= 3;
        }
        System.out.println("3^" + n + " = " + power);

        input.close();
    }
}