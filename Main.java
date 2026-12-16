import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = Integer.parseInt(scan.nextLine());
        int b = Integer.parseInt(scan.nextLine());
        for (int i = 0; i < a; i++) {
            for (int u = 0; u < b; u++) {
                if (i == 0 || u == 0) {
                    System.out.print("#");
                } else {
                    System.out.print("*");
                }     
            }   
            System.out.print("\n");
        } 
    }
}
