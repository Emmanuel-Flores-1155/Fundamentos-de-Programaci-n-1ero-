import java.util.Scanner;

public class Practica10 {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        final int NIÑO = 12;
        final int ADOLESCENTE = 17;
        final int ADULTO = 59;
        final double DESCUENTO = 0.15;

        String nombre, categoria;
        int edad, opcion;
        int contadorNiños = 0, contadorAdolescentes = 0, contadorAdultos = 0, contadorAdultosMayores = 0;
        int totalPacientes = 0;
        double costo, descuento, totalPagar, dineroRecaudado = 0, descuentosAplicados = 0;

        System.out.println("========================================");
        System.out.println(" REGISTRO DE PACIENTES - CENTRO MEDICO ");
        System.out.println("========================================");
        do {
            System.out.println("\n" + "========== MENU PRINCIPAL ==========");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Mostrar resumen del dia");
            System.out.println("0. Finalizar programa");
            System.out.print("Seleccione una opcion: ");
            opcion = leer.nextInt();
            leer.nextLine();
            switch (opcion) {

                case 1:
                    System.out.println("\n" + "--- REGISTRO DE PACIENTE ---");
                    System.out.print("Ingrese el nombre: ");
                    nombre = leer.nextLine();
                    System.out.print("Ingrese la edad: ");
                    edad = leer.nextInt();
                    System.out.print("Costo de la consulta: $");
                    costo = leer.nextDouble();
                    leer.nextLine();
                    descuento = 0;
                    totalPagar = costo;

                    if (edad < 0 || costo < 0) {
                        System.out.println("Error: la edad y el costo no pueden ser negativos.");
                    }
                    if (edad < NIÑO) {
                        categoria = "Niño";
                        contadorNiños++;
                    } else if (edad <= ADOLESCENTE) {
                        categoria = "Adolescente";
                        contadorAdolescentes++;
                    } else if (edad <= ADULTO) {
                        categoria = "Adulto";
                        contadorAdultos++;
                    } else {
                        categoria = "Adulto mayor";
                        contadorAdultosMayores++;
                        descuento = costo * DESCUENTO;
                        totalPagar = costo - descuento;
                    }
                    totalPacientes++;
                    dineroRecaudado += totalPagar;
                    descuentosAplicados += descuento;

                    System.out.println("\n" + "--- DATOS DEL PACIENTE ---");
                    System.out.println("Nombre: " + nombre);
                    System.out.println("Edad: " + edad + " años");
                    System.out.println("Categoria: " + categoria);
                    System.out.println("Costo original: $" + costo);
                    System.out.println("Descuento: $" + descuento);
                    System.out.println("Total a pagar: $" + totalPagar);
                    break;

                case 2:
                    System.out.println("\n" + "======= RESUMEN DEL DIA =======");
                    System.out.println("Total de pacientes: " + totalPacientes);
                    System.out.println("Niños: " + contadorNiños);
                    System.out.println("Adolescentes: " + contadorAdolescentes);
                    System.out.println("Adultos: " + contadorAdultos);
                    System.out.println("Adultos mayores: " + contadorAdultosMayores);
                    System.out.println("Dinero recaudado: $" + dineroRecaudado);
                    System.out.println("Descuentos aplicados: " + descuentosAplicados);

                    if (totalPacientes > 0) {
                        double promedio = dineroRecaudado / totalPacientes;
                        System.out.printf("Promedio pagado por paciente: $" + promedio);
                    } else {
                        System.out.println("No hay pacientes registrados para calcular el promedio.");
                    }
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion no valida intente nuevamente.");
            }
        } while (opcion != 0);
    }
}