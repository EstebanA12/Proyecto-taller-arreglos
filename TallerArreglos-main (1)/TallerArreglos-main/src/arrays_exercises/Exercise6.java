package arrays_exercises;
import utils.Utility6;
import javax.swing.*;

public class Exercise6 {
    public static void execute() {
        int[] numbers = new int[10];
        
        // Solicitar 10 números enteros usando JOptionPane
        for (int i = 0; i < 10; i++) {
            String input = JOptionPane.showInputDialog(
                null, 
                "Ingrese el número " + (i + 1) + ":",
                "Ejercicio 6: Promedio en el arreglo",
                JOptionPane.QUESTION_MESSAGE
            );
            
            try {
                numbers[i] = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    null,
                    "Por favor ingrese un número entero válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
                i--; // Repetir la entrada para este índice
            }
        }
        
        // Llamar al método en Utility6 para verificar el promedio
        Utility6.checkAverageInArray(numbers);
    }
}
