package utils;
import javax.swing.*;

public class Utility9 {
    public static void showNumbersInRange(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            showMessage("El arreglo está vacío.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        StringBuilder result = new StringBuilder();
        result.append("Números ingresados: ").append(java.util.Arrays.toString(numbers)).append("\n\n");

        // Para cada número en el arreglo
        for (int i = 0; i < numbers.length; i++) {
            int currentNumber = numbers[i];
            result.append("Número ").append(i + 1).append(" (").append(currentNumber).append("): ");
            
            // Determinar si es ascendente o descendente
            if (currentNumber > 1) {
                // Números de 1 a n (ascendente)
                for (int j = 1; j <= currentNumber; j++) {
                    result.append(j);
                    if (j < currentNumber) result.append(", ");
                }
            } else if (currentNumber < 1) {
                // Números de 1 a n (descendente, para números negativos)
                for (int j = 1; j >= currentNumber; j--) {
                    result.append(j);
                    if (j > currentNumber) result.append(", ");
                }
            } else {
                // Si es 1, solo mostrar 1
                result.append("1");
            }
            result.append("\n\n");
        }

        showMessage(result.toString(), "Números comprendidos - Ejercicio 9", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(
            null,
            message,
            title,
            messageType
        );
    }
}
