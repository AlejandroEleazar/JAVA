package libro.KnowledgeBase.T2_Condicionales.Ejercicios;

import java.util.Scanner;

/**
 * 
 * EjercicioP2_1
 * 
 * Sabiendo que para calcular la letra de un documento nacional de identidad el algoritmo es el siguiente:
 *  - obtener el modulo 23 del número del DNI.
 *  - segun el modulo obtenido y la siguiente tabla se asigna la letra correspondiente al DNI:
 *  
 * Diseñar una aplicación en la que, dado un número de DNI, calcule la letra que le corresponde.
 * 
 * @author ADRR
 * @version 1.0
 */
public class EjercicioP2_1 {
    
    private static final char[] LETTERS = {
        'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F',
        'P', 'D', 'X', 'B', 'N', 'J', 'Z', 'S',
        'Q', 'V', 'H', 'L', 'C', 'K', 'E'
    };

    private static final int DNI_LENGTH = 8;
    private static final int MODULO = 23;

    public static void main(String[] args) {
        
        //Try-With-Resources: Cierra el objeto Scanner automaticamente al finalizar el programa.
        try (Scanner sc = new Scanner(System.in)) {
            
            int dni = readDNI(sc);
            char letter = calculateLetter(dni);

            System.out.printf(
                "La letra que corresponde al número del DNI %s es: %c",
                dni,
                letter
            );
        }

    }

    /**
     * Lee y valida la entrada  por teclado de un número entero.
     * 
     * @param sc Objeto Scanner para leer la entrada por teclado.
     * @return El número entero del DNI validado.
     */
    private static int readDNI(Scanner sc){
        while (true) {

            System.out.print("Introduce tu número del DNI para calcular la letra: ");

            if (!sc.hasNextInt()) {
                System.out.println("ERROR: Introduce un número valido de DNI");
                sc.next();
                continue;
            }

            int dniNumber = sc.nextInt();
            String dni = String.valueOf(dniNumber);

            if (dni.length() == DNI_LENGTH) {
                return dniNumber;
            }

            System.out.println("ERROR: DNI no valido.");
        }
    }

    /**
     * Calcula la letra correspondiente al DNI.
     * 
     * @param dni Número de DNI.
     * @return Letra correspondiente al DNI.
     */
    private static char calculateLetter(int dni){
       return LETTERS[dni % MODULO];
    }

}