package Unit_02.Chapter_06.Q_02_06_01;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String letter = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String input = scan.nextLine();
        int shift = Integer.parseInt(scan.nextLine());
        String output = "";
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == ' ') {
                output += " ";
                continue;
            }
            int index = letter.indexOf(input.charAt(i));
            int newIndex = index + shift; 
            newIndex = (newIndex + 26) % 26;
            output += letter.charAt(newIndex);
        }
        System.out.println(output);
        scan.close();
    }
}
