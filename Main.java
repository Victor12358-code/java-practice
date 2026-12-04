import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int m = Integer.parseInt(scan.nextLine());
        int n = Integer.parseInt(scan.nextLine());
        for (int i = 0; i < m; i++) {
            for (int u = 0; u < n; u++) {
                if (i == 0 || i == m - 1) {
                    System.out.print("#");
                } else if (u == 0 || u == n - 1) {
                    System.out.print("#");
                } else {
                    System.out.print(".");
                }
            }
            System.out.print("\n");
        }
        scan.close();
    }
}
