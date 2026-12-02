import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String letter = "ABCDEFGH";
        for (int i = 0; i < 8; i ++) {
            for (int u = 0; u < 8; u++) {
                System.out.printf("%s%s ", i + 1, letter.charAt(u));
            }
            System.out.print("\n");
        }
        scan.close();
    }
}
