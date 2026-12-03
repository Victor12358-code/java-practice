package Unit_02.Chapter_04.Q_02_04_02;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan =  new Scanner(System.in);
        int totalOne = totalPoint(scan);
        int N = 1;
        int total = totalOne;
        
        while (totalOne != 180) {
            N++;
            totalOne = totalPoint(scan);
            total += totalOne;
        }
        
        if (N == 1) {
            System.out.printf("It took %s turn to hit 180.\nTotal points thrown: %s", N, total);
        } else {
            System.out.printf("It took %s turns to hit 180.\nTotal points thrown: %s", N, total);
        }
        scan.close();
    }

    public static int totalPoint (Scanner scanner) {
        int first = Integer.parseInt(scanner.nextLine());
        int second = Integer.parseInt(scanner.nextLine());
        int third = Integer.parseInt(scanner.nextLine());
        return first + second + third;
    }
}
