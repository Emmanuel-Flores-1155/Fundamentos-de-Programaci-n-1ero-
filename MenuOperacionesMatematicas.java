import java.util.Scanner;

public class MenuOperacionesMatematicas {
    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int cuadradoN, cuboN, parImpar, sumaNN1, resultado;
        int opcion, repetir;

        do {
            System.out.println("----------------------------");
            System.out.println("*** MENU DE OPERACIONES ***");
            System.out.println("----------------------------");
            System.out.println("1- Calcular el cuadrado");
            System.out.println("2- Calcular el cubo");
            System.out.println("3- Determinar par o impar");
            System.out.println("4- Suma de 1 hasta N");
            System.out.println("5- Salir");
            System.out.print("Elige una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("*** CALCULAR EL CUADRADO ***");
                    System.out.print("Ingresa un número positivo: ");
                    cuadradoN = entrada.nextInt();
                    if (cuadradoN > 0) {
                        resultado = cuadradoN * cuadradoN;
                        System.out.println("El cuadrado es: " + resultado);
                    } else {
                        System.out.println("ERROR: EL NÚMERO DEBE SER POSITIVO");
                    }
                    break;
                case 2:
                    System.out.println("*** CALCULAR EL CUBO ***");
                    System.out.print("Ingresa un número positivo: ");
                    cuboN = entrada.nextInt();
                    if (cuboN > 0) {
                        resultado = cuboN * cuboN * cuboN;
                        System.out.println("El cubo es: " + resultado);
                    } else {
                        System.out.println("ERROR: EL NÚMERO DEBE SER POSITIVO");
                    }
                    break;
                case 3:
                    System.out.println("*** DETERMINAR PAR O IMPAR ***");
                    System.out.print("Ingresa un número: ");
                    parImpar = entrada.nextInt();
                    if (parImpar % 2 == 0) {
                        System.out.println("EL NÚMERO ES PAR");
                    } else {
                        System.out.println("EL NÚMERO ES IMPAR");
                    }
                    break;
                case 4:
                    System.out.println("*** SUMA DE 1 HASTA N ***");
                    System.out.print("Ingresa un número positivo: ");
                    sumaNN1 = entrada.nextInt();
                    if (sumaNN1 > 0) {
                        resultado = 0;
                        for (int i = 1; i <= sumaNN1; i++) {
                            resultado = resultado + i;
                        }
                        System.out.println("La suma es: " + resultado);
                    } else {
                        System.out.println("ERROR: EL NÚMERO DEBE SER POSITIVO");
                    }
                    break;
                case 5:
                    System.out.println("OPERACIONES FINALIZADAS");
                    System.out.println("¡HASTA PRONTO!");
                    break;
                default:
                    System.out.println("ERROR: OPCIÓN NO VALIDA");
                    break;
            }
        } while (opcion != 5);
    }
}
