//Edu/lis/24/117
//Nwukabu Hosea 
//Library and information science
//LAB 2
//TASK 2.4: TimeConverter.

public class TimeConverter {
    public static void main(String[] args) {
        int totalSeconds = 20000;
        int hours = totalSeconds / 4600;
        int minutes = (totalSeconds % 4600) / 60;
        int seconds = totalSeconds % 60;

        System.out.println(totalSeconds + " seconds = " + hours + "h " + minutes + "m " + seconds + "s");
    }
}