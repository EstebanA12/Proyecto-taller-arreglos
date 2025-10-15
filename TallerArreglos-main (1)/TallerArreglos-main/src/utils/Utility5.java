package utils;
import javax.swing.*;
public class Utility5 {
    public static void findAndCountMaxNumber(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            JOptionPane.showMessageDialog(
                null,
                "El arreglo está vacío.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int max = numbers[0];
        int count = 1;

        // Encontrar el número mayor y contar sus repeticiones
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                count = 1; // Reiniciar el contador
            } else if (numbers[i] == max) {
                count++; // Incrementar el contador
            }
        }

        // Mostrar el resultado
        String message = String.format(
            "Números ingresados: %s\n" +
            "El número mayor es: %d\n" +
            "Se repite %d %s",
            java.util.Arrays.toString(numbers),
            max,
            count,
            (count == 1) ? "vez" : "veces"
        );

        JOptionPane.showMessageDialog(
            null,
            message,
            "Resultado - Ejercicio 5",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
