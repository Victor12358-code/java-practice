package Unit_02.Chapter_06.Q_02_06_02;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String letterUpper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String letterLower = letterUpper.toLowerCase();
        String input = scan.nextLine();
        int k1 = Integer.parseInt(scan.nextLine());
        int k2 = Integer.parseInt(scan.nextLine());
        int k3 = Integer.parseInt(scan.nextLine());
        String output = "";
        int u = 0;
        for (int i = 0; i < input.length(); i++) {
            if (!Character.isLetter(input.charAt(i))) {
                    output += input.charAt(i);
                    continue;
            }      
            if (u % 3 == 0) {
                if (letterUpper.indexOf(input.charAt(i)) != -1) {
                    int index = letterUpper.indexOf(input.charAt(i));
                    int newIndex = index + k1;
                    newIndex = (newIndex + 26) % 26;
                    output += letterUpper.charAt(newIndex);
                } else {
                    int index = letterLower.indexOf(input.charAt(i));
                    int newIndex = index + k1;
                    newIndex = (newIndex + 26) % 26;
                    output += letterLower.charAt(newIndex);
                } 
            u++;  
            } else if (u % 3 == 1) {
                if (letterUpper.indexOf(input.charAt(i)) != -1) {
                    int index = letterUpper.indexOf(input.charAt(i));
                    int newIndex = index + k2;
                    newIndex = (newIndex + 26) % 26;
                    output += letterUpper.charAt(newIndex);
                } else {
                    int index = letterLower.indexOf(input.charAt(i));
                    int newIndex = index + k2;
                    newIndex = (newIndex + 26) % 26;
                    output += letterLower.charAt(newIndex);
                }
            u++;
            } else {
                if (letterUpper.indexOf(input.charAt(i)) != -1) {
                    int index = letterUpper.indexOf(input.charAt(i));
                    int newIndex = index + k3;
                    newIndex = (newIndex + 26) % 26;
                    output += letterUpper.charAt(newIndex);
                } else {
                    int index = letterLower.indexOf(input.charAt(i));
                    int newIndex = index + k3;
                    newIndex = (newIndex + 26) % 26;
                    output += letterLower.charAt(newIndex);
                }
            u++;
            }
        }
    System.out.println(output);
    scan.close();
    }
}
