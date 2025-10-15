package utils;

import javax.swing.*;

public class Utility8 {
    public static void processSurveyData(String[] ids, int[] genders, int[] works, double[] salaries) {
        int totalStudents = ids.length;
        if (totalStudents == 0) {
            showMessage("No hay datos para procesar.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Contadores
        int maleCount = 0;
        int femaleCount = 0;
        int workingMales = 0;
        int workingFemales = 0;
        double totalMaleSalary = 0;
        double totalFemaleSalary = 0;
        int[] ageRanges = new int[4]; // 0: 0-18, 1: 19-25, 2: 26-35, 3: 36+
        int[] workStatus = new int[2]; // 0: No trabaja, 1: Sí trabaja
        int[] genderCount = new int[2]; // 0: Masculino, 1: Femenino

        // Procesar los datos
        for (int i = 0; i < totalStudents; i++) {
            // Contar por género
            if (genders[i] == 1) { // Masculino
                maleCount++;
                genderCount[0]++;
                if (works[i] == 1) { // Si trabaja
                    workingMales++;
                    totalMaleSalary += salaries[i];
                    workStatus[1]++;
                } else {
                    workStatus[0]++;
                }
            } else if (genders[i] == 2) { // Femenino
                femaleCount++;
                genderCount[1]++;
                if (works[i] == 1) { // Si trabaja
                    workingFemales++;
                    totalFemaleSalary += salaries[i];
                    workStatus[1]++;
                } else {
                    workStatus[0]++;
                }
            }
        }

        // Calcular porcentajes
        double malePercentage = (double) maleCount / totalStudents * 100;
        double femalePercentage = (double) femaleCount / totalStudents * 100;
        
        // Calcular porcentajes de estudiantes que trabajan
        double workingMalesPercentage = maleCount > 0 ? (double) workingMales / maleCount * 100 : 0;
        double workingFemalesPercentage = femaleCount > 0 ? (double) workingFemales / femaleCount * 100 : 0;
        
        // Calcular sueldos promedios
        double avgMaleSalary = workingMales > 0 ? totalMaleSalary / workingMales : 0;
        double avgFemaleSalary = workingFemales > 0 ? totalFemaleSalary / workingFemales : 0;

        // Construir el mensaje de resultados
        StringBuilder result = new StringBuilder();
        result.append(String.format("=== RESULTADOS DE LA ENCUESTA ===%n%n"));
        result.append(String.format("Total de estudiantes encuestados: %d%n%n", totalStudents));
        
        result.append(String.format("Distribución por género:%n"));
        result.append(String.format("- Hombres: %.2f%% (%d estudiantes)%n", malePercentage, maleCount));
        result.append(String.format("- Mujeres: %.2f%% (%d estudiantes)%n%n", femalePercentage, femaleCount));
        
        result.append(String.format("Estudiantes que trabajan:%n"));
        result.append(String.format("- Hombres que trabajan: %.2f%% (%d de %d)%n", 
            workingMalesPercentage, workingMales, maleCount));
        result.append(String.format("  • Sueldo promedio: $%,.2f%n%n", avgMaleSalary));
        
        result.append(String.format("- Mujeres que trabajan: %.2f%% (%d de %d)%n", 
            workingFemalesPercentage, workingFemales, femaleCount));
        result.append(String.format("  • Sueldo promedio: $%,.2f%n", avgFemaleSalary));

        // Mostrar resultados
        showMessage(result.toString(), "Resultados de la Encuesta", JOptionPane.INFORMATION_MESSAGE);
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
