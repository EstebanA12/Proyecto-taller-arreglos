package arrays_exercises;

import java.util.Scanner;
import utils.Utility4;

public class Exercise4 {
    public static void execute() {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[10];
        
        System.out.println("\nEjercicio 4: Números terminados en 4");
        System.out.println("Por favor ingrese 10 números enteros:");
        
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
        
        Utility4.findNumbersEndingWithFour(numbers);
        scanner.close();
    }
}
