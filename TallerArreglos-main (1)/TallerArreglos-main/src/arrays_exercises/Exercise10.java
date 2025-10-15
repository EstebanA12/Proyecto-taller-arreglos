package arrays_exercises;
import utils.Utility10;
import javax.swing.*;

public class Exercise10 {
    public static void execute() {
        int numStudents = 0;
        
        try {
            String input = JOptionPane.showInputDialog(
                null,
                "Ingrese la cantidad de estudiantes a encuestar:",
                "Encuesta Universitaria",
                JOptionPane.QUESTION_MESSAGE
            );
            
            if (input == null) return; // Si el usuario cancela
            
            numStudents = Integer.parseInt(input);
            if (numStudents <= 0) {
                JOptionPane.showMessageDialog(
                    null,
                    "Debe ingresar un número mayor que cero.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            
            String[] ids = new String[numStudents];
            int[] genders = new int[numStudents];
            int[] works = new int[numStudents];
            double[] salaries = new double[numStudents];
            
            // Solicitar datos de cada estudiante
            for (int i = 0; i < numStudents; i++) {
                // ID
                String id = JOptionPane.showInputDialog(
                    null,
                    String.format("Estudiante %d de %d%nIngrese la cédula:", i + 1, numStudents),
                    "Datos del Estudiante",
                    JOptionPane.QUESTION_MESSAGE
                );
                if (id == null) return; // Si el usuario cancela
                
                // Género
                String genderInput = JOptionPane.showInputDialog(
                    null,
                    String.format("Estudiante %d de %d%nGénero:%n1. Masculino%n2. Femenino", 
                                i + 1, numStudents),
                    "Seleccione el género",
                    JOptionPane.QUESTION_MESSAGE
                );
                if (genderInput == null) return;
                
                // Trabaja
                String workInput = JOptionPane.showInputDialog(
                    null,
                    String.format("Estudiante %d de %d%n¿Trabaja?%n1. Sí%n2. No", 
                                i + 1, numStudents),
                    "Información laboral",
                    JOptionPane.QUESTION_MESSAGE
                );
                if (workInput == null) return;
                
                double salary = 0;
                int workStatus = Integer.parseInt(workInput);
                if (workStatus == 1) {
                    // Si trabaja, pedir sueldo
                    String salaryInput = JOptionPane.showInputDialog(
                        null,
                        String.format("Estudiante %d de %d%nIngrese el sueldo:", 
                                    i + 1, numStudents),
                        "Sueldo",
                        JOptionPane.QUESTION_MESSAGE
                    );
                    if (salaryInput == null) return;
                    salary = Double.parseDouble(salaryInput);
                }
                
                // Almacenar los datos
                ids[i] = id;
                genders[i] = Integer.parseInt(genderInput);
                works[i] = workStatus;
                salaries[i] = salary;
            }
            
            // Procesar los datos
            Utility10.processSurveyData(ids, genders, works, salaries);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                null,
                "Error en el formato de los datos ingresados.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
