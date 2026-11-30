package libro.KnowledgeBase.T2_Condicionales.Ejercicios;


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
 * @version 1.0
 * 
 */
public class Ejercicio2_12 {
    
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
                isValidMonth(month)?  isValidDay(day, month) : "incorrecta"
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
     * Comprueba si el número de mes es válido.
     * 
     * @param month Número de mes que se va a comprobar.
     * @return {@code true} es un mes valido.
     *         {@code false} es un mes incorrecto.
     */
    private static boolean isValidMonth(int month){
        return month >= 1 && month <= 12; 
    }

    /**
     * Comprueba si el día es válido para el mes indicado.
     * 
     * @param day Número de dia que se va a comprobar.
     * @param month Número de mes introducido por el usuario.
     * @return {@code "correcta"} si el día es valido.
     *         {@code "incorrecta"} si el día no es valido.
     */
    private static String isValidDay(int day, int month){
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
             if (day >= 1 && day <= 31) {
                return "correcta";
             }
          
            case 4:
            case 6:
            case 9:
            case 11:
             if (day >= 1 && day <= 30) {
                return "correcta";
             }
            
            case 2:
                if (day >= 1 && day <= 28) {
                return "correcta";
             }
            
            default:
                return "incorrecta";

        }
    }

}
