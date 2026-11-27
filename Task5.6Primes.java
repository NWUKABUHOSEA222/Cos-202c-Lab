//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 5
//TASK 5.6: Primes.

public class Primes {
    public static void main(String[] args) {
        for (int num = 2; num <= 200; num++) {
            boolean isPrime = true;

            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}