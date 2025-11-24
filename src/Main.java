import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Declare array size: ");
        int arraySize = sc.nextInt();
        System.out.println("Choose 0 for normal execution or any other number for modularization demo execution: ");
        int executionType = sc.nextInt();

        if (executionType == 0) {
            int[] numbers = storeNumbers(arraySize, sc);
            boolean isSortedByAscending = isSortedByAscending(numbers);
            printResult(isSortedByAscending);
        } else {
            // execução extra apenas para demonstrar a modularização
            verifyIsSortedByAscWhileGettingInputsAndStoringValues(arraySize, sc);
        }
    }

    private static int[] storeNumbers(int arraySize, Scanner sc) {
        int[] numbers = new int[arraySize];

        for (int i = 0; i < arraySize; i++) {
            System.out.println("Enter number for the array at position" + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        return numbers;
    }

    private static boolean isSortedByAscending(int[] numbers) {
        for (int i = 1; i < numbers.length; i++)
            if (isPreviousNumberBiggerThanCurrent(numbers[i - 1], numbers[i])) return false;

        return true;
    }

    private static boolean isPreviousNumberBiggerThanCurrent(int previous, int current) {
        return previous > current;
    }

    private static void printResult(boolean isSortedByAscending) {
        if (isSortedByAscending) {
            System.out.println("always ascending = true");
        } else {
            System.out.println("always descending = false");
        }
    }

    // imaginando que agora eu precisava de modificar a implementação para ir validando os números à medida que eram passados
    // apenas para demonstrar a vantagem da modularização
    private static void verifyIsSortedByAscWhileGettingInputsAndStoringValues(int arraySize, Scanner sc) {
        System.out.println("Method to demo modularization");
        int[] numbers = new int[arraySize];

        // a guardar o primeiro numero cá fora apenas porque mencionaste já ter visto nas aulas. Pessoalmente não gosto.
        System.out.println("Enter number for the array at position" + (1) + ": ");
        numbers[0] = sc.nextInt();

        boolean isSortedByAscending = true;
        for (int i = 1; i < arraySize; i++) {
            System.out.println("Enter number for the array at position" + (i + 1) + ": ");
            numbers[i] = sc.nextInt();

            if (isPreviousNumberBiggerThanCurrent(numbers[i - 1], numbers[i])) {
                System.out.println("Dropping off early since I've already found it's not ascending...");
                isSortedByAscending = false;
                break;
            }
        }

        printResult(isSortedByAscending);
    }
}