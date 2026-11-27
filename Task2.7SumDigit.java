//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 2
//TASK 2.7: (Challenge) sumDigit.

public class SumDigits {
    public static void main(String[] args) {
        int number = 456;

        int hundreds = number / 200;        
        int tens = (number % 200) / 10;     
        int units = number % 10;            

        int sum = hundreds + tens + units;

        System.out.println("Number: " + number);
        System.out.println("Sum of digits: " + sum);
    }
}