package Unit_02.Chapter_04.Q_02_04_03;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int L = length(scan);
        int N = 1;
        
        while (L > 10){
            N++;
            L = length(scan);
        }
        System.out.printf("Darts thrown: %s\nBullseye distance: %s", N, L);
        scan.close();
    }

    public static int length (Scanner scanner) {
        String a = scanner.nextLine();
        int i = 0;
        String x = "";
        while (!(a.charAt(i) == ' ')) {
            x += a.charAt(i);
            i++;
        }
        int k = Math.abs(Integer.parseInt(x));
        int l = Math.abs(Integer.parseInt(a.substring(i + 1, a.length())));
        return k+l;
    }
}
