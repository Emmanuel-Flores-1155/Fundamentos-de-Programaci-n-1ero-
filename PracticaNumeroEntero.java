import java.util.Scanner;

public class PracticaNumeroEntero {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        int N, sumaPares = 0, divisibles3 = 0;
        int sumaPrimos = 0, cantidadPrimos = 0;
        int contador;
        double promedio;

        System.out.println("*** SISTEMA DE NÚMEROS ***");
        System.out.print("Ingresa un número entero positivo: ");
        N = leer.nextInt();

        while (N <= 0) {
            System.out.print("Ingresa un número positivo: ");
            N = leer.nextInt();
        }
        System.out.println("\n" + "*** RESULTADOS ***");
        System.out.println("SU NÚMERO ES: " + N);
        System.out.println("Números primos encontrados:");
        for (int i = 1; i <= N; i++) {
            if (i % 2 == 0) {
                sumaPares = sumaPares + i;
            } if (i % 3 == 0) {
                divisibles3++;
            } if (i >= 2) {
                contador = 0;
                for (int j = 1; j <= i; j++) {
                    if (i % j == 0) {
                        contador++;
                    }
                } if (contador == 2) {
                    System.out.println(i);
                    sumaPrimos = sumaPrimos + i;
                    cantidadPrimos++;
                }
            }
        } if (cantidadPrimos > 0) {
            promedio = (double) sumaPrimos / cantidadPrimos;
        } else {
            promedio = 0;
            }
        System.out.println("Suma de los números pares: " + sumaPares);
        System.out.println("Cantidad de números divisibles entre 3: " + divisibles3);
        System.out.println("Cantidad de números primos: " + cantidadPrimos);
        System.out.println("Promedio de los números primos: " + promedio);
        }
    }

