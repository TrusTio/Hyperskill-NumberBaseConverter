package converter;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number in decimal system: ");
        int numberInDecimal = scanner.nextInt();

        System.out.println("Enter target base: ");
        int targetBase = scanner.nextInt();

        printResult(numberInDecimal,targetBase);
    }

    public static void printResult(int numberInDecimal, int targetBase) {
        String result = switch (targetBase) {
            case 2 -> Integer.toBinaryString(numberInDecimal);
            case 8 -> Integer.toOctalString(numberInDecimal);
            case 16 -> Integer.toHexString(numberInDecimal);
            default -> "";
        };
        System.out.println("Conversion result: " + result);
    }
}
