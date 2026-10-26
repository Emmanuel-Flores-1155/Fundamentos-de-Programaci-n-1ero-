import java.util.Scanner;

public class SimuladorDeAhorroMensual {
    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int dineroIncial, metaAhorro, metaMensualFijjo;
        int meses = 0, plazo, repetir;
        double intereses = 0, saldo;

        System.out.println("*** SISTEMA DE AHORRO ***");
        System.out.print("INGRESA TU DINERO PARA AHORRO: $");
        dineroIncial = entrada.nextInt();
        System.out.print("INGRESA TU META DE AHORRO: $");
        metaAhorro = entrada.nextInt();
        System.out.print("INGRESA TU META DE AHORRO MENSUAL FIJO: $");
        metaMensualFijjo = entrada.nextInt();

        while (dineroIncial <= 0 || metaAhorro <= 0 || metaMensualFijjo <= 0) {
            System.out.println("ERROR: TUS INGRESOS DEBEN SER POSITIVOS");
            System.out.print("INGRESA TU DINERO PARA AHORRO: $");
            dineroIncial = entrada.nextInt();
            System.out.print("INGRESA TU META DE AHORRO: $");
            metaAhorro = entrada.nextInt();
            System.out.print("INGRESA TU META DE AHORRO MENSUAL FIJO: $");
            metaMensualFijjo = entrada.nextInt();
        }
        do {
            System.out.println("\nSELECCIONA EL PLAZO DE AHORRO");
            System.out.println("1) 6 meses");
            System.out.println("2) 12 meses");
            System.out.println("3) 24 meses");
            System.out.print("ELIGE UNA OPCIÓN: ");
            plazo = entrada.nextInt();

            switch (plazo) {
                case 1:
                    plazo = 6;
                    break;
                case 2:
                    plazo = 12;
                    break;
                case 3:
                    plazo = 24;
                    break;
                default:
                    System.out.println("¡OPCIÓN NO VALIDA!");
                    plazo = 0;
            } if (plazo > 0) {
                saldo = dineroIncial;
                intereses = 0;
                meses = 0;
                for (int i = 1; i <= plazo; i++) {
                    saldo = saldo + metaMensualFijjo;
                    double interesMes = saldo * 0.01;
                    saldo = saldo + interesMes;
                    intereses = intereses + interesMes;
                    meses = i;
                    if (saldo >= metaAhorro) {
                        System.out.println("META ALCANZADA EN EL MES: " + meses);
                        break;
                    }
                }
                System.out.println("\n*** RESULTADOS DEL AHORRO ***");
                System.out.println("SALDO FINAL: $" + saldo);
                System.out.println("INTERESES GENERADOS: $" + intereses);
                if (saldo >= metaAhorro) {
                    System.out.println("¡SE HA LOGRADO LA META DE AHORRO!");
                } else {
                    System.out.println("NO SE ALCANZO LA META DE AHORRO");
                    System.out.println("MESES SIMULADOS: " + meses);
                }
            }
            System.out.print("\n¿DESEAS REALIZAR OTRA SIMULACIÓN? (1 = SI, 2 = NO): ");
            repetir = entrada.nextInt();
        } while (repetir == 1);
        System.out.println("HASTA PRONTO");
    }
}
