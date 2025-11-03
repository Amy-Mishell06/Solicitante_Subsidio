package ec.gob.subsidio.modelo;

public class SolicitanteSubsidio {
    private String nombreCompleto;
    private String cedula;
    private double ingresosMensuales;
    private int cantidadVehiculos;
    private boolean viveEnEcuador;

    public SolicitanteSubsidio(String nombreCompleto, String cedula, double ingresosMensuales, int cantidadVehiculos, boolean viveEnEcuador) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        setIngresosMensuales(ingresosMensuales);
        setCantidadVehiculos(cantidadVehiculos);
        this.viveEnEcuador = viveEnEcuador;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public double getIngresosMensuales() {
        return ingresosMensuales;
    }

    public void setIngresosMensuales(double ingresosMensuales) {
        if (ingresosMensuales >= 470) {
            this.ingresosMensuales = ingresosMensuales;
        } else {
            this.ingresosMensuales = 470;
        }
    }

    public int getCantidadVehiculos() {
        return cantidadVehiculos;
    }

    public void setCantidadVehiculos(int cantidadVehiculos) {
        if (cantidadVehiculos >= 0) {
            this.cantidadVehiculos = cantidadVehiculos;
        } else {
            this.cantidadVehiculos = 0;
        }
    }

    public boolean isViveEnEcuador() {
        return viveEnEcuador;
    }

    public void setViveEnEcuador(boolean viveEnEcuador) {
        this.viveEnEcuador = viveEnEcuador;
    }

    public boolean subsidioAprobado() {
        return (ingresosMensuales <= 1200) && (cantidadVehiculos == 0) && (viveEnEcuador);
    }

    public String generarResultado() {
        String resultado = "--- Resultado de la evaluación ---\n ";
        if (subsidioAprobado()) {
            resultado += "Subsidio aprobado: cumple con todos los requisitos establecidos por el Gobierno del Ecuador";
        } else {
            resultado += "Subsidio rechazado.\nMotivos:";
            if (ingresosMensuales > 1200) resultado += "\n- Ingresos mayores a $1200.";
            if (cantidadVehiculos > 0) resultado += "\n- Posee vehículos registrados.";
            if (!viveEnEcuador) resultado += "\n- No reside en Ecuador.";
        }
        return resultado;
    }

    public String toString() {
        return "Datos del solicitante:\n" +
                "Nombre: " + nombreCompleto + "\n" +
                "Cédula: " + cedula + "\n" +
                "Ingresos: $" + ingresosMensuales + "\n" +
                "Vehículos: " + cantidadVehiculos + "\n" +
                "Vive en Ecuador: " + viveEnEcuador;
    }

    public static void mostrarReglasSubsidio() {
        System.out.println("=== Requisitos para obtener el subsidio ===");
        System.out.println("- Ingresos mensuales menores o iguales a $1,200");
        System.out.println("- No poseer ningún vehículo registrado");
        System.out.println("- Residir en Ecuador");
    }

    public double calcularConsumoMensual() {
        double kmPorGalon = 40;
        double kmBase = 400; // recorrido mensual base
        return kmBase / kmPorGalon;
    }

    public double calcularConsumoMensual(double kmExtra) {
        double kmPorGalon = 40;
        double kmBase = 400; // recorrido base
        return (kmBase + kmExtra) / kmPorGalon;
    }

}