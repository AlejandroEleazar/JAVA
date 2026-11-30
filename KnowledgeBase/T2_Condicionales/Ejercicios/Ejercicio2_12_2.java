package libro.KnowledgeBase.T2_Condicionales.Ejercicios;

import java.time.Month;
import java.util.Scanner;

/**
 * 
 * Ejercicio2_12
 * 
 * Pedir el día, mes y año de una fecha (en número) e indicar si la fecha es correcta.
 * Existen meses de 28, 30 y 31 dias.
 * 
 * NO SE CONSIDERAN AÑOS BISIESTOS.
 * 
 * @author ADRR
 * @version 2.0
 * 
 */
public class Ejercicio2_12_2 {
    public static void main(String[] args) {
          //Try-with-resources Cierra el Scanner automaticamente al finalizar.
        try (Scanner sc = new Scanner(System.in)) { 
            
            int day, month, year;

            day = readNumber(sc, "día");
            month = readNumber(sc, "mes");
            year = readNumber(sc, "año");

            System.out.printf(
                "La fecha introducida: %d/%d/%d es %s.%n", 
                day, 
                month, 
                year,
                isValidDate(day, month)? "correcta" : "incorrecta"
            );

        }
    }


    /**
     * Lee y valida un número entero introducido por el usuario.
     * 
     * @param sc Objeto Scanner utilizado para leer la entrada por teclado.
     * @param field Indica si el número solicitado corresponde al día, mes o año.
     * @return El número entero valido introducido por el usuario.
     */
    private static int readNumber(Scanner sc, String field){

        System.out.printf("Introduce el %s de la fecha: ", field);

        while (!sc.hasNextInt()) {
            System.out.println("ERROR: Introduce un valor valido:");
            sc.next();
        }

        return sc.nextInt();
    }


    /**
     * comprueba si el día es válido para el mes indicado.
     * 
     * @param day Número de día que se va a comprobar.
     * @param month Número del mes que se va a comprobar.
     * @return {@code true} si el día es válido para el mes indicado.
     *         {@code false}  si el mes o el día son incorrectos.
     */
   private static boolean isValidDate(int day, int month){

        if (month < 1 || month > 12) {
            return false;
        }

        int maxDays = Month.of(month).maxLength(); //Devuelve el número de días de cada mes

        if (month == Month.FEBRUARY.getValue()) {
            maxDays -=1;
        }

        return day >= 1 && day <= maxDays;
   }
}