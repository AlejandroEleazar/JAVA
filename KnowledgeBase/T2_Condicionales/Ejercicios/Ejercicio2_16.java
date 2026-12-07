package libro.KnowledgeBase.T2_Condicionales.Ejercicios;

import java.util.Scanner;

/**
 * 
 * Ejercicio2_16
 * 
 * Solicitar un número comprendido entre 1 y 99. 
 * El programa debe mostrarlo escrito.
 * 
 * EJ: 56 --> Cincuenta y seis.
 */
public class Ejercicio2_16 {

    private static final int MIN_VALUE = 1;
    private static final int MAX_VALUE = 99;

    public static void main(String[] args) {
        
        //Try-with-resources: Cierra el Scanner automaticamente al finalizar.
        try (Scanner sc = new Scanner(System.in)) {
            int number = readNumber(sc);
            String textNumber = numberToText(number);

            System.out.printf(
                "%d -> %s%n",
                number,
                textNumber
            );
        }
    }

    /**
     * Lee y valida un número entero introducido por el usuario.
     * 
     * @param sc Objeto Scanner utilizado para leer la entrada por teclado.
     * @return Número entero valido introducido por el usuario.
     */
    private static int readNumber(Scanner sc){
        while (true) {
            
            System.out.printf(
                "Introduce un número entero entre %d - %d: ",
                MIN_VALUE,
                MAX_VALUE
            );

            if (!sc.hasNextInt()) {
                System.out.println("ERROR: Valor no valido. Introduce un número entero");
                sc.next();
                continue;
            }

            int number = sc.nextInt();

            if (number >= MIN_VALUE && number <= MAX_VALUE) {
                return number;
            }

            System.out.printf(
                "ERROR: Introduce un número que este entre %d - %d%n",
                MIN_VALUE,
                MAX_VALUE
            );
        }
    }

    /**
     * Convierte un número entero en su representación textual.
     * 
     * @param number Número entero que se va a procesar.
     * @return Representación textual del número.
     */
    private static String numberToText(int number){

        String aux = "";

        // Tratamiento especial de los números del 10 al 15.
        if (number >= 10 && number <= 15) {
            switch (number) {
                case 10:
                    aux = "Diez";
                    break;
                case 11:
                    aux = "Once";
                    break;
                case 12:
                    aux = "Doce";
                    break;
                case 13:
                    aux = "Trece";
                    break;
                case 14:
                    aux = "Catorce";
                    break;
                case 15:
                    aux = "Quince";
                    break;
            }
        }else{
            int unidades = number % 10;
            int decenas = number / 10;

            // Obtiene la representación textual de las decenas.
            switch (decenas) {
                case 1:
                    aux = "Dieci";                    
                    break;
                case 2:
                    aux = "Veinte";
                    break;
                                
                case 3:
                    aux = "Treinta";
                    break;
                case 4:
                    aux = "Cuarenta";
                    break;
                case 5:
                    aux = "Cincuenta";
                    break;
                case 6:
                    aux = "Sesenta";
                    break;
                case 7:
                    aux = "Setenta";
                    break;
                case 8:
                    aux = "Ochenta";
                    break; 
                case 9:
                    aux = "Noventa";                    
                    break;                
            }

            // Añade "y" cuando se trata de números entre 31 y 99
            // que tienen unidades distintas de cero.
            if (decenas != 0 && decenas != 1 && unidades != 0){
                aux += " y ";
            }

            
            // Obtiene la representación textual de las unidades.
            switch (unidades) {
                case 1:
                    aux += "uno";
                    break;
                case 2:
                    aux += "dos";
                    break;
                case 3:
                    aux += "tres";
                    break;
                case 4:
                    aux += "cuatro";
                    break;
                case 5:
                    aux += "cinco";
                    break;
                case 6:
                    aux += "seis";
                    break;
                case 7:
                    aux += "siete";
                    break;
                case 8:
                    aux += "ocho";
                    break;
                case 9:
                    aux += "nueve";                    
                    break;
            }
        }

        return aux;
    }
}
