import java.util.Scanner;

public class AnalisisDeNumerosAmigos {
    static void main(String[] args) {
        Scanner entarda = new Scanner(System.in);

        int N1, N2, sumaN1, sumaN2;
        int contadorN1, contadorN2;
        int opcion, repetir;

        do {
            System.out.println("----------------------------------");
            System.out.println("*** ANÁLISIS DE NÚMEROS AMIGOS ***");
            System.out.println("----------------------------------");
            System.out.println("=== SOLO SE ADMITEN NÚMEROS ENTEROS POSITIVOS ===\n");
            System.out.print("Ingresa un numero entero positivo N1: ");
            N1 = entarda.nextInt();
            System.out.print("Ingresa un numero entero positivo N2: ");
            N2 = entarda.nextInt();

            while (N1 <= 0 || N2 <= 0) {
                System.out.println("\nERROR: LOS NÚMEROS DEBEN SER POSITIVOS");
                System.out.print("Ingresa un numero entero positivo N1: ");
                N1 = entarda.nextInt();
                System.out.print("Ingresa un numero entero positivo N2: ");
                N2 = entarda.nextInt();
            }
            sumaN1 = 0;
            sumaN2 = 0;
            contadorN1 = 0;
            contadorN2 = 0;
            for (int i = 1; i < N1; i++) {
                if (N1 % i == 0) {
                    sumaN1 = sumaN1 + i;
                    contadorN1++;
                }
            } for (int i = 1; i < N2; i++) {
                if (N2 % i == 0) {
                    sumaN2 = sumaN2 + i;
                    contadorN2++;
                }
            }
            System.out.println("\n1. Mostrar sumas de divisores");
            System.out.println("2. Mostrar solo el resultado");
            System.out.print("Elige una opción: ");
            opcion = entarda.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\nDIVISORES DE " + N1);
                    System.out.println("Suma de divisores: " + sumaN1);
                    System.out.println("Cantidad de divisores: " + contadorN1);
                    System.out.println("\nDIVISORES DE " + N2);
                    System.out.println("Suma de divisores: " + sumaN2);
                    System.out.println("Cantidad de divisores: " + contadorN2);
                    if (N1 != N2 && sumaN1 == N2 && sumaN2 == N1) {
                        System.out.println("\n¡LOS NÚMEROS SON AMIGOS!");
                    } else {
                        System.out.println("\n¡LOS NÚMEROS NO SON AMIGOS!");
                    }
                    break;
                case 2:
                    if (N1 != N2 && sumaN1 == N2 && sumaN2 == N1) {
                        System.out.println("\n¡LOS NÚMEROS SON AMIGOS!");
                    } else {
                        System.out.println("\n¡LOS NÚMEROS NO SON AMIGOS!");
                    }
                    break;
                default:
                    System.out.println("OPCIÓN NO VALIDA");
                    break;
            }
            System.out.print("\n¿Deseas analizar otra pareja? (1 = SI, 2 = NO): ");
            repetir = entarda.nextInt();
        } while (repetir == 1);
        System.out.println("HASTA PRONTO");
    }
}
