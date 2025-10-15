package utils;
import javax.swing.*;

public class Utility2 {
    public static int[] readIntegerArray(String message, int size) {
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            String input = JOptionPane.showInputDialog(message + " " + (i + 1) + ":");
            if (input == null) {
                // User clicked Cancel, exit the program
                JOptionPane.showMessageDialog(null, "Operación cancelada por el usuario");
                System.exit(0);
            }
            try {
                numbers[i] = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Debe ingresar un número entero válido");
                i--; // Retry the same index
            }
        }
        return numbers;
    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int findLargestPrimePosition(int[] array) {
        int maxPrime = Integer.MIN_VALUE;
        int position = -1;
        
        for (int i = 0; i < array.length; i++) {
            if (array[i] > maxPrime && isPrime(array[i])) {
                maxPrime = array[i];
                position = i;
            }
        }
        
        return position;
    }
}
