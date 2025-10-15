package utils;

public class Utility4 {
    public static void findNumbersEndingWithFour(int[] numbers) {
        System.out.println("\nNúmeros que terminan en 4 y sus posiciones:");
        boolean found = false;
        
        for (int i = 0; i < numbers.length; i++) {
            // Usamos el valor absoluto para manejar números negativos
            int num = Math.abs(numbers[i]);
            // Verificamos si el último dígito es 4
            if (num % 10 == 4) {
                System.out.println("Número: " + numbers[i] + " en la posición: " + i);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No se encontraron números que terminen en 4.");
        }
    }
}
