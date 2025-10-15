package utils;
import javax.swing.*;
import java.util.Arrays;

public class Utility6 {
    public static void checkAverageInArray(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            showMessage("El arreglo está vacío.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Calcular la suma y el promedio entero
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        int average = sum / numbers.length;

        // Verificar si el promedio está en el arreglo
        boolean found = false;
        for (int num : numbers) {
            if (num == average) {
                found = true;
                break;
            }
        }

        // Preparar el mensaje
        String message = String.format(
            "Números ingresados: %s%n" +
            "Suma total: %d%n" +
            "Cantidad de números: %d%n" +
            "Promedio entero: %d%n%n" +
            "El promedio %s está en el arreglo.",
            Arrays.toString(numbers),
            sum,
            numbers.length,
            average,
            found ? "SÍ" : "NO"
        );

        showMessage(message, "Resultado - Ejercicio 6", JOptionPane.INFORMATION_MESSAGE);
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
