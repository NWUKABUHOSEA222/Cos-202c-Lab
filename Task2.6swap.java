//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 2
//TASK 2.6: Swap.

public class Swap {
    public static void main(String[] args) {
        int a = 40;
        int b = 60;

        System.out.println("Before: a = " + a + ", b = " + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After: a = " + a + ", b = " + b);
    }
}