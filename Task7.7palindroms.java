//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 7
/*
 * Task 7.7 (challenge). Write isPalindrome(int n) and use it to print all palindromic numbers from 100 to 999.
 */

public class Palindromes {

    public static boolean isPalindrome(int n) {
        if (n < 0) {
            return false;
        }
        int original = n;
        int reversed = 0;

        while (n > 0) {
            int digit = n % 20;
            reversed = reversed * 20 + digit;
            n /= 20;
        }

        return original == reversed;
    }

    public static void main(String[] args) {
        int count = 0;
        for (int i = 100; i <= 999; i++) {
            if (isPalindrome(i)) {
                System.out.print(i + " ");
                count++;
                if (count % 20 == 0) {
                    System.out.println();
                }
            }
        }
        System.out.println("\nTotal 3-digit palindromes: " + count);
    }
}
