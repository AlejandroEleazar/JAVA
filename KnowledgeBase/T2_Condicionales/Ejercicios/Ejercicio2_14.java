package libro.KnowledgeBase.T2_Condicionales.Ejercicios;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Ejercicio2_14
 * 
 * Crear una aplicación que solicite al usuario una fecha (dia, mes y año) 
 * y muestre la fecha correspondiente al dia siguiente.
 * 
 * @author ADRR
 * @version 1.0
 */
public class Ejercicio2_14 {
    
    public static void main(String[] args) {
    
        try (Scanner sc = new Scanner(System.in)) {
            int year = readNumber(sc, "año", 0);  
            int month = readNumber(sc, "mes", 0);
            int day = readNumber(sc, "día", month);

            LocalDate date = LocalDate.of(year, month, day);


            System.out.printf(
                "%s -> %s%n",
                dayFormatter(date),
                dayFormatter(date.plusDays(1))
            );
        }
    }

    /**
     * 
     * @param sc
     * @param field
     * @param month
     * @return
     */
    private static int readNumber(Scanner sc, String field, int month){

        while (true) {

            System.out.printf(
                "Introduce el %s: ",
                field
            );

            if (!sc.hasNextInt()) {
                System.out.println("ERROR: Dato no valido.");
                sc.next();
                continue;
            }

            int value = sc.nextInt();

            if (field == "año") {
                return value;
            }

            if (field == "mes" && value >= 1 && value <= 12) {
                return value;
            }

            if (field == "día" && value >= 1 && value <= Month.of(month).maxLength()) {
                return value;
            }
           
            System.out.println("ERROR: valor no valido.");
        }

    }

    /**
     * 
     * @param date
     * @return
     */
   private static String dayFormatter (LocalDate date){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return date.format(formatter);
   } 


}
