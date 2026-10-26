import java.util.Scanner;

public class PracticaNumeroParImpar {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        final int MINIMO = 1;
        int N, sumaPares, sumaImpares, cantidadPares, cantidadImpares;
        int respuesta;

        do {
            sumaPares = 0;
            sumaImpares = 0;
            cantidadPares = 0;
            cantidadImpares = 0;

            System.out.println("*** SISTEMA DE NÚMEROS PAR E IMPAR ***");
            System.out.print("Ingresa un numero entero positivo: ");
            N = leer.nextInt();
            while (N < MINIMO) {
                System.out.print("DEBES INGRESAR UN NÚMERO MAYOR QUE 0: ");
                N = leer.nextInt();
            } for (int i = 1; i <= N; i++) {
                if (i % 2 == 0) {
                    sumaPares = sumaPares + i;
                    cantidadPares++;
                } else {
                    sumaImpares = sumaImpares + i;
                    cantidadImpares++;
                }
            }
            System.out.println("\n*** RESULTADOS ***");
            System.out.println("SUMA DE LOS NÚMEROS PARES: " + sumaPares);
            System.out.println("CANTIDAD DE NÚMERO PARES: " + cantidadPares);
            System.out.println("SUMA DE LOS NÚMEROS IMPARES: " + sumaImpares);
            System.out.println("CANTIDAD DE NÚMEROS IMPARES: " + cantidadImpares);

            System.out.println("\nDeseas realizar otro calculo?");
            System.out.println("1. Si");
            System.out.println("0. No");
            System.out.print("Selecciona una opción: ");
            respuesta = leer.nextInt();
            System.out.println("\n");

            while (respuesta != 1 && respuesta != 0) {
                System.out.print("INGRESA 1 PARA (SI), 0 PARA (NO): ");
                respuesta = leer.nextInt();
                System.out.println("\n");
            }
        } while (respuesta == 1);
        System.out.println("ADIOS");
    }
}