package utils; 
import javax.swing.*;
import java.util.Arrays;

public class Utility7 {
    public static void findNumberWithLargestDigitSum(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            showMessage("El arreglo está vacío.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int maxSum = -1;
        int numberWithMaxSum = 0;
        int position = -1;

        for (int i = 0; i < numbers.length; i++) {
            int currentSum = calculateDigitSum(Math.abs(numbers[i]));
            
            if (currentSum > maxSum) {
                maxSum = currentSum;
                numberWithMaxSum = numbers[i];
                position = i;
            }
        }

        // Preparar el mensaje
        String message = String.format(
            "Números ingresados: %s%n%n" +
            "El número con la mayor suma de dígitos es: %d%n" +
            "Posición en el arreglo: %d%n" +
            "Suma de sus dígitos: %d",
            Arrays.toString(numbers),
            numberWithMaxSum,
            position,
            maxSum
        );

        showMessage(message, "Resultado - Ejercicio 7", JOptionPane.INFORMATION_MESSAGE);
    }

    // Método auxiliar para calcular la suma de los dígitos de un número
    private static int calculateDigitSum(int number) {
        int sum = 0;
        number = Math.abs(number); // Tomar el valor absoluto para números negativos
        
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        
        return sum;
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
