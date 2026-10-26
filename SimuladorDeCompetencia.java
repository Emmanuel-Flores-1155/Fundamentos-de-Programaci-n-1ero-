import java.util.Scanner;

public class SimuladorDeCompetencia {
    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int participantes, opcion, repetir;
        int ganador, bajas, medias, altas;
        double distancia, total, promedio;
        double totalGeneral, mayorDistancia, promedioGeneral;

        do {
            System.out.println("\n------------------------------------");
            System.out.println(" *** COMPETENCIA DE RESISTENCIA ***");
            System.out.println("------------------------------------");
            System.out.print("Ingresa la cantidad de participantes: ");
            participantes = entrada.nextInt();
            while (participantes <= 0) {
                System.out.println("ERROR: DEBE SER MAYOR A CERO");
                System.out.print("Ingresa la cantidad de participantes: ");
                participantes = entrada.nextInt();
            }
            totalGeneral = 0;
            mayorDistancia = -1;
            ganador = 0;
            for (int i = 1; i <= participantes; i++) {
                System.out.println("\n*** PARTICIPANTE " + i + " ***");
                total = 0;
                bajas = 0;
                medias = 0;
                altas = 0;
                for (int j = 1; j <= 5; j++) {
                    System.out.print("Distancia de la ronda " + j + " (km): ");
                    distancia = entrada.nextDouble();
                    while (distancia < 0) {
                        System.out.println("ERROR: LA DISTANCIA NO PUEDE SER NEGATIVA");
                        System.out.print("Ingresa nuevamente la distancia: ");
                        distancia = entrada.nextDouble();
                    }
                    total = total + distancia;
                    if (distancia < 2) {
                        bajas++;
                    } else if (distancia <= 4) {
                        medias++;
                    } else {
                        altas++;
                    }
                }
                promedio = total / 5;
                totalGeneral = totalGeneral + total;
                System.out.println("\n*** RESULTADOS DEL PARTICIPANTE " + i + " ***");
                System.out.println("Distancia total: " + total + "Km");
                System.out.println("Promedio por ronda: %" + promedio);
                System.out.println("Rondas bajas: " + bajas);
                System.out.println("Rondas medias: " + medias);
                System.out.println("Rondas altas: " + altas);
                if (total > mayorDistancia) {
                    mayorDistancia = total;
                    ganador = i;
                }
            }
            promedioGeneral = totalGeneral / participantes;
            System.out.println("\n*** ESTADISTICAS GENERALES ***");
            System.out.println("1. Mostrar distancia total");
            System.out.println("2. Mostrar promedio general");
            System.out.println("3. Mostrar ganador");
            System.out.println("4. Mostrar todas las estadisticas");
            System.out.print("Elige una opción: ");
            opcion = entrada.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Distancia total: " + totalGeneral + "Km");
                    break;
                case 2:
                    System.out.println("Promedio por participante: %" + promedioGeneral);
                    break;
                case 3:
                    System.out.println("Ganador: participante " + ganador);
                    System.out.println("Distancia acumulada: " + mayorDistancia + "Km");
                    break;
                case 4:
                    System.out.println("Distancia total: " + totalGeneral + "Km");
                    System.out.println("Promedio por participante: %" + promedioGeneral);
                    System.out.println("Ganador: participante " + ganador);
                    System.out.println("Distancia del ganador: " + mayorDistancia + "Km");
                    break;
                default:
                    System.out.println("OPCIÓN NO VALIDA");
                    break;
            }
            System.out.print("\n¿Deseas registrar otra competencia? (1 = SI, 2 = NO): ");
            repetir = entrada.nextInt();
        } while (repetir == 1);
    }
}
