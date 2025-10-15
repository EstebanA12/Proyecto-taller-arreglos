package utils;
import javax.swing.*;

public class Utility1 {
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

    public static int findLargestNumberPosition(int[] array) {
        if (array == null || array.length == 0) {
            return -1;
        }

        int max = array[0];
        int position = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
                position = i;
            }
        }
        
        return position;
    }
}
