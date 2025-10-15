package arrays_exercises;
import utils.Utility1;
import javax.swing.*;

public class Exercise1 {
    public static void execute() {
        // Call main with empty arguments
        main(new String[]{});
    }
    
    public static void main(String[] args) {
        // Read 10 numbers from the user
        int[] numbers = Utility1.readIntegerArray("Ingrese el número", 10);
        
        // Find the position of the largest number
        int position = Utility1.findLargestNumberPosition(numbers);
        
        // Show the result (adding 1 to position to make it 1-based for display)
        JOptionPane.showMessageDialog(null, 
            "El número más grande es: " + numbers[position] + 
            "\nSe encuentra en la posición: " + (position + 1));
    }
}
