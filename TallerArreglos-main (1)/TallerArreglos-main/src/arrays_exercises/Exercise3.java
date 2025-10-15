package arrays_exercises;
import utils.Utility3;
import javax.swing.*;

public class Exercise3 {
    public static void execute() {
        // Find 10 prime numbers between 100 and 300
        int[] primes = Utility3.findPrimesInRange(100, 300, 10);
        
        // Display the results
        String message = "Los 10 primeros números primos entre 100 y 300 son:\n\n" + 
                        Utility3.arrayToString(primes);
        
        JOptionPane.showMessageDialog(null, message, "Números Primos", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        execute();
    }
}
