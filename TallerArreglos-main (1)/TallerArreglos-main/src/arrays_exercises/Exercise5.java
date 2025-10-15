package arrays_exercises;
import utils.Utility5;
import javax.swing.*;

public class Exercise5 {
    public static void execute() {
        int[] numbers = new int[10];
        
        // Solicitar 10 números enteros usando JOptionPane
        for (int i = 0; i < 10; i++) {
            String input = JOptionPane.showInputDialog(
                null, 
                "Ingrese el número " + (i + 1) + ":",
                "Ejercicio 5: Número mayor y sus repeticiones",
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
        
        // Llamar al método en Utility5 para encontrar el mayor y sus repeticiones
        Utility5.findAndCountMaxNumber(numbers);
    }
}
