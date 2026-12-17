package Unit_03.Chapter_03.Q_03_03_01;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean weekday = scan.nextBoolean();
        boolean vacation = scan.nextBoolean();
        System.out.println(sleepIn(weekday, vacation));
    }

    public static boolean sleepIn(boolean weekday, boolean vacation) {
    if (weekday == true && vacation == false) {
       return false;
    } else {
        return true;
    }
    }
}
