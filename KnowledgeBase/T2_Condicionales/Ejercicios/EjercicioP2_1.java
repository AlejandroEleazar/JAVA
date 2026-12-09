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
 */
public class EjercicioP2_1 {
    
    private static final char[] letter = {
        'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F',
        'P', 'D', 'X', 'B', 'N', 'J', 'Z', 'S',
        'Q', 'V', 'H', 'L', 'C', 'K', 'E'
    };

    private static final int MAX_VALUE = 8;

    public static void main(String[] args) {
        
        try (Scanner sc = new Scanner(System.in)) {
            
            int dni = readDNI(sc);
            int rest = calculateValueDni(dni);

            System.out.printf(
                "La letra que corresponde al número del DNI %s es: %c",
                dni,
                letter[rest]
            );
        }

    }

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

            if (dni.length() == MAX_VALUE) {
                return dniNumber;
            }

            System.out.println("ERROR: DNI no valido.");
            
        }
    }

    private static int calculateValueDni(int dni){
       return dni % 23;
    }

}