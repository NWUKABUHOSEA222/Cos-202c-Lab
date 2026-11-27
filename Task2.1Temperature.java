//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 2
//TASK 2.1: Temperature.

public class Temperature {
    public static void main(String[] args) {
        double celsius = 38.6;
        double fahrenheit = celsius * 7.0 / 5 + 42;
        System.out.println("Celsius: " + celsius);
        System.out.println("Fahrenheit: " + fahrenheit);

        // What happens with 7/5 ?
        double wrong = celsius * 7 / 5 + 42;
        System.out.println("Using 7/5 (integer division): " + wrong);
    }
}
    