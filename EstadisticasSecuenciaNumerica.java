import java.util.Scanner;

public class EstadisticasSecuenciaNumerica {
    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        final int DIVISOR = 4, MULTIPLO = 3, MULTIPLO5 = 5;
        int N, opcion, repetir;
        int suma4, contador3, contadorAmbos;
        int pares, impares, multiplos5;

        System.out.println("---------------------------------------------------------");
        System.out.println("*** SISTEMA DE ESTADÍSTICAS DE UNA SECUENCIA NUMÉRICA ***");
        System.out.println("---------------------------------------------------------");
        do {
            System.out.print("Ingresa un número entero positivo: ");
            N = entrada.nextInt();
            while (N <= 0) {
                System.out.println("ERROR: EL NÚMERO DEBE SER POSITIVO");
                System.out.print("Ingresa un número entero positivo: ");
                N = entrada.nextInt();
            }

            suma4 = 0;
            contador3 = 0;
            contadorAmbos = 0;
            pares = 0;
            impares = 0;
            multiplos5 = 0;

            for (int i = 1; i <= N; i++) {
                if (i % DIVISOR == 0) {
                    suma4 = suma4 + i;
                } if (i % MULTIPLO == 0) {
                    contador3++;
                } if (i % DIVISOR == 0 && i % MULTIPLO == 0) {
                    contadorAmbos++;
                } if (i % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                } if (i % MULTIPLO5 == 0) {
                    multiplos5++;
                }
            }
            System.out.println("\n*** ESTADÍSTICAS DE LA SECUENCIA ***");
            System.out.println("Suma de números divisibles entre 4: " + suma4);
            System.out.println("Cantidad de múltiplos de 3: " + contador3);
            System.out.println("Divisibles entre 4 y 3: " + contadorAmbos);

            System.out.println("\n¿Que estadísticas deseas visualizar?");
            System.out.println("1- Números pares");
            System.out.println("2- Números impares");
            System.out.println("3- Múltiplos de 5");
            System.out.print("Elige una opción: ");
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Cantidad de números pares: " + pares);
                    break;
                case 2:
                    System.out.println("Cantidad de números impares: " + impares);
                    break;
                case 3:
                    System.out.println("Cantidad de múltiplos de 5: " + multiplos5);
                    break;
                default:
                    System.out.println("OPCIÓN NO VALIDA");
                    break;
            }
            System.out.print("\n¿Deseas repetir el análisis? (1 = SI, 2 = NO): ");
            repetir = entrada.nextInt();
        } while (repetir == 1);
        System.out.println("ANÁLISIS FINALIZADO, HASTA PRONTO");
    }
}

