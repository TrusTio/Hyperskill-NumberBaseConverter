package converter;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String modeOfOperation;
        do {
            System.out.println("Do you want to convert /from decimal or /to decimal? (To quit type /exit)");
            modeOfOperation = scanner.nextLine();
            if (modeOfOperation.equals("/exit")) break;

            switch (modeOfOperation) {
                case "/from":
                    printResultFromDecimal(scanner);
                    break;
                case "/to":
                    printResultToDecimal(scanner);
                    break;
            }

        } while (true);

        scanner.close();
    }

    public static void printResultFromDecimal(Scanner scanner) {
        System.out.println("Enter number in decimal system: ");
        int numberInDecimal = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter target base: ");
        int targetBase = Integer.parseInt(scanner.nextLine());

        String result = switch (targetBase) {
            case 2 -> Integer.toBinaryString(numberInDecimal);
            case 8 -> Integer.toOctalString(numberInDecimal);
            case 16 -> Integer.toHexString(numberInDecimal);
            default -> "";
        };
        System.out.println("Conversion result: " + result);
    }

    public static void printResultToDecimal(Scanner scanner) {
        System.out.println("Enter source number: ");
        String sourceNumber = scanner.nextLine();

        System.out.println("Enter source base: ");
        int sourceBase = Integer.parseInt(scanner.nextLine());

        int result = Integer.parseInt(sourceNumber, sourceBase);
        System.out.println("Conversion to decimal result: " + result);
    }
}
