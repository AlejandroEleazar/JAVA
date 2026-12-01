package libro.KnowledgeBase.T2_Condicionales.Ejercicios;

import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Scanner;

/**
 * Ejercicio2_15
 * 
 * Solicita al usuario un número comprendido entre 1 y 7,
 * correspondiente a un día de la semana, y muestra su nombre.
 * 
 * EJ: el 1 es lunes.
 * 
 * @author ADRR
 * @version 1.0
 */
public class Ejercicio2_15 {
    
    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 7;

    public static void main(String[] args) {
        
        //Try-With-Resources: Cierra el Scanner automaticamente al finalizar. 
        try (Scanner sc = new Scanner(System.in)) {
            
            int dayNumber = readNumber(sc);

            DayOfWeek dayOfWeek = DayOfWeek.of(dayNumber);

            System.out.printf(
                "El %dº dia de la semana es: %s",
                dayNumber,
                dayOfWeek.getDisplayName(TextStyle.FULL, Locale.forLanguageTag("es-ES")) // Obtiene el nombre completo del día de la semana en español.
            );
        } 
    }

    /**
     * Lee y valida un número entero introducido por el usuario.
     * 
     * @param sc Objeto Scanner utilizado para leer la entrada por teclado.
     * @return El número entero valido introducido por el usuario.
     */
    private static int readNumber(Scanner sc){

        while (true) {
            
            System.out.print("Introduce el número del día de la semana: ");

            if (!sc.hasNextInt()) {
                System.out.println("ERROR: valor no valido.");
                sc.next();
                continue;
            }

            int day = sc.nextInt();

            if (day >= MIN_VALUE && day <= MAX_VALUE) {
                return day;
            }

            System.out.println("ERROR: Número no valido.");
        }

    }
}
