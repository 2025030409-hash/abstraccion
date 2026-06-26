import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Sistema de Cálculo de Tiempo de Viaje ===");

        System.out.print("Ingrese la matrícula del camión: ");
        String matriculaCamion = sc.nextLine();

        System.out.print("Ingrese la matrícula del avión: ");
        String matriculaAvion = sc.nextLine();

        System.out.print("Ingrese la distancia en kilómetros: ");
        double distancia = sc.nextDouble();

        Vehiculo camion = new Camion(matriculaCamion);
        Vehiculo avion = new AvionCarga(matriculaAvion);

        System.out.println("\nResultados:");
        System.out.printf("Camión (%s): %.2f horas%n",
                camion.getMatricula(),
                camion.calcularTiempoViaje(distancia));

        System.out.printf("Avión de Carga (%s): %.2f horas%n",
                avion.getMatricula(),
                avion.calcularTiempoViaje(distancia));

        sc.close();
    }
}