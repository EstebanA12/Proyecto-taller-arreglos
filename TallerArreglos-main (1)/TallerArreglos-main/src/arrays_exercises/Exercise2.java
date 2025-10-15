package arrays_exercises;
import utils.Utility2;
import javax.swing.*;

public class Exercise2 {
    public static void execute() {
        // Read 10 numbers from the user
        int[] numbers = Utility2.readIntegerArray("Ingrese el número", 10);
        
        // Find the position of the largest prime number
        int position = Utility2.findLargestPrimePosition(numbers);
        
        // Show the result
        if (position == -1) {
            JOptionPane.showMessageDialog(null, 
                "No se encontraron números primos en la lista");
        } else {
            JOptionPane.showMessageDialog(null, 
                "El número primo más grande es: " + numbers[position] + 
                "\nSe encuentra en la posición: " + (position + 1));
        }
    }
    
    public static void main(String[] args) {
        execute();
    }
}
