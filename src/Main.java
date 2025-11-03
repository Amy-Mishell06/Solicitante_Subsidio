import java.util.Scanner;
import ec.gob.subsidio.modelo.SolicitanteSubsidio;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SolicitanteSubsidio.mostrarReglasSubsidio();
        System.out.println();

        System.out.print("--------------------------------------------\n");
        System.out.print("Ingrese su nombre completo: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese su cédula: ");
        String cedula = sc.nextLine();

        System.out.print("Ingrese sus ingresos mensuales: ");
        double ingresos = sc.nextDouble();

        System.out.print("Ingrese la cantidad de vehículos registrados: ");
        int vehiculos = sc.nextInt();

        System.out.print("¿Vive en Ecuador? (true/false): ");
        boolean vive = sc.nextBoolean();

        SolicitanteSubsidio solicitante = new SolicitanteSubsidio(nombre, cedula, ingresos, vehiculos, vive);

        System.out.println("-----------------------------------------\n");
        System.out.println();
        System.out.println(solicitante.toString());
        System.out.println(solicitante.generarResultado());

        double consumoBase = solicitante.calcularConsumoMensual();

        double consumoConExtra = solicitante.calcularConsumoMensual(80);

        System.out.println("\nConsumo mensual estimado (sin km extra): " + consumoBase + " galones");
        System.out.println("Consumo con kilómetros extra (80 km adicionales): " + consumoConExtra + " galones");

    }
}