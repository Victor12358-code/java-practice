package Unit_02.Chapter_06.Q_02_06_02;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String letterUpper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String letterLower = letterUpper.toLowerCase();
        String input = scan.nextLine();
        int k1 = keyInput(scan);
        int k2 = keyInput(scan);
        int k3 = keyInput(scan);
        String output = "";
        int u = 0;

        for (int i = 0; i < input.length(); i++) {
            if (!Character.isLetter(input.charAt(i))) {
                    output += input.charAt(i);
                    continue;
            } else if (u % 3 == 0) {
                output += encryptCharacter(input.charAt(i), letterUpper, letterLower, k1);
            u++;  
            } else if (u % 3 == 1) {
                output += encryptCharacter(input.charAt(i), letterUpper, letterLower, k2);
            u++;
            } else {
                output += encryptCharacter(input.charAt(i), letterUpper, letterLower, k3);
            u++;
            }
        }
    System.out.println(output);
    scan.close();
    }

    public static int keyInput(Scanner scanner) {
        return Integer.parseInt(scanner.nextLine());
    }

    public static char encryptCharacter(char unencryptedChar, String uppercaseAlphabet, String lowercaseAlphabet, int key) {
        if (Character.isUpperCase(unencryptedChar)) {
            int index = uppercaseAlphabet.indexOf(unencryptedChar);
            int newIndex = index + key;
            newIndex = (newIndex + 26) % 26;
            return uppercaseAlphabet.charAt(newIndex);
        } else {
            int index = lowercaseAlphabet.indexOf(unencryptedChar);
            int newIndex = index + key;
            newIndex = (newIndex + 26) % 26;
            return lowercaseAlphabet.charAt(newIndex);
        }
    }
}
