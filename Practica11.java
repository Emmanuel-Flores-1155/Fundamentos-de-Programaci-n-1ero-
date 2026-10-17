import java.util.Scanner;

public class Practica11{

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        final double DESCUENTO = 0.05;
        final int LITROS_DESCUENTO = 40;

        int contadorCargas = 0;
        int contadorDescuentos = 0;
        int opcion = 1;

        double litros, precioLitro, promedio, importe, descuento, total;
        double totalLitros = 0;
        double importeAcumulado = 0;
        double totalCobrado = 0;

        System.out.println("=== REGISTRO DE CARGAS DE GASOLINA ===");
        do {
            System.out.println("\n--- NUEVA CARGA ---");
            System.out.print("LITROS CARGADOS: ");
            litros = leer.nextDouble();
            System.out.print("PRECIO POR LITRO: $");
            precioLitro = leer.nextDouble();
            if (litros < 0 || precioLitro <= 0) {
                System.out.println("ERROR: LOS LITROS Y EL PRECIO DEBEN SER MAYORES QUE CERO");
            }
            importe = litros * precioLitro;
            descuento = 0;
            total = importe;
            if (litros >= LITROS_DESCUENTO) {
                descuento = importe * DESCUENTO;
                total = importe - descuento;
                contadorDescuentos++;
            }
            contadorCargas++;
            totalLitros += litros;
            importeAcumulado += importe;
            totalCobrado += total;

            System.out.println("\n=== DATOS DE LA CARGA ===");
            System.out.println("LITROS CARGADOS: " + litros);
            System.out.println("PRECIO POR LITRO: $" + precioLitro);
            System.out.println("IMPORTE ORIGINAL: $" + importe);
            System.out.println("DESCUENTO: $" + descuento);
            System.out.println("TOTAL A PAGAR: $" + total);

            System.out.println("\n¿DESEA REGISTRAR OTRA CARGA?");
            System.out.println("1. SI");
            System.out.println("0. FINALIZAR");
            System.out.print("OPCION: ");
            opcion = leer.nextInt();
        } while (opcion != 0);
        System.out.println("\n====== RESUMEN DEL DIA ======");
        System.out.println("CARGAS REGISTRADAS: " + contadorCargas);
        System.out.println("CARGAS CON DESCUENTO: " + contadorDescuentos);
        System.out.println("LITROS VENDIDOS: " + totalLitros);
        System.out.println("IMPORTE ANTES DE DESCUENTOS: $" + importeAcumulado);
        System.out.println("TOTAL COBRADO: $" + totalCobrado);
        if (contadorCargas > 0) {
            promedio = totalCobrado / contadorCargas;
            System.out.println("IMPORTE PROMEDIO POR CARGA: $" + promedio);
        } else {
            System.out.println("NO SE REGISTRARON CARGAS");
        }
    }
}