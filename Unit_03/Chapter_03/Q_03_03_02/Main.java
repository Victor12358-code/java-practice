package Unit_03.Chapter_03.Q_03_03_02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = Integer.parseInt(scan.nextLine());
        System.out.println(diff21(x));
    }

    public static int diff21(int n) {
    if (n <= 21) {
        return 21 - n;
    } else {
        return 2 * (n - 21);
    }
    }
}
