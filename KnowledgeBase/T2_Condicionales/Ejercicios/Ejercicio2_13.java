package libro.KnowledgeBase.T2_Condicionales.Ejercicios;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

/**
 * 
 * Ejercicio2_13
 * 
 * Escribir un programa que pida una hora de la forma:
 *  - hora : minutos : segundos
 * 
 * Debe mostrar la hora 1 segundo más tarde.
 *  EJ: 10:41:59 --> 10:42:00
 * 
 * @author ADRR
 * @version 1.0
 */
public class Ejercicio2_13 {
    
    public static void main(String[] args) {

        //Try-with-resources: Cierra automaticamente el Scanner al finalizar.
        try (Scanner sc = new Scanner(System.in)) {

            int hour = readNumber(sc, TimeField.HOUR);
            int minute = readNumber(sc, TimeField.MINUTE);
            int second = readNumber(sc, TimeField.SECOND);

            LocalTime time = LocalTime.of(hour, minute, second);

            System.out.printf(
                "%s --> %s %n", 
                time, 
                timeOneSecondLater(time) //otra opcion es -> time.plusSeconds(1)
            );
            
        }
    }

    /**
     * Lee y valida un número entero introducido por el usuario.
     * 
     * @param sc Objeto Scanner utilizado para leer la entrada por teclado.
     * @param timeField Constante del enumerado Time que identifica el campo que se va a validar.
     * @param field Indica si el número solicitado corresponde a hora, minutos o segundos.
     * @return El número entero valido introducido por el usuario.
     */
    private static int readNumber(Scanner sc,TimeField field){

        while (true) {
            System.out.printf(
                "Introduce %s : ", 
                field.description
            );

            if (!sc.hasNextInt()) {
                System.out.println("ERROR: valor introducido no valido.");
                sc.next();
                continue;
            }

            int value = sc.nextInt();

            if (value >= field.min && value <= field.max) {
                return value;
            }

            System.out.println("ERROR: Valor no valido.");
        }
    }

    /**
     * Calcula la hora un segundo después de la hora indicada.
     * 
     * @param time Hora que se desea incrementar.
     * @return La hora resultante después de añadir un segundo.
     */
    private static LocalTime timeOneSecondLater(LocalTime time){
        return time.plus(1, ChronoUnit.SECONDS);
    }

    /**
     *   Define los campos de una hora junto con su descripción
     * y los límites permitidos para su validación.
     * 
     */
    private enum TimeField {
        HOUR("la hora", 0, 23),
        MINUTE("los minutos", 0, 59),
        SECOND ("los segundos", 0, 59);

        /** Descripción del campo que se solicita al usuario. */
        private final String description;

        /** Valor mínimo permitido para el campo. */
        private final int min;

        /** Valor máximo permitido para el campo. */
        private final int max;


        /**
         * Inicializa un campo de hora con su descripción y límites de validación.
         * 
         * @param description Descripción del campo.
         * @param min Valor mínimo permitido.
         * @param max Valor máximo permitido.
         */
        TimeField(String description, int min, int max){
            this.description = description;
            this.min = min;
            this.max = max;
        }

    }
}
