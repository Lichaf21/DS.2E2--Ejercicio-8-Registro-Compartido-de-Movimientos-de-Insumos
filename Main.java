import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        RegistroMovimientosInsumos registro = RegistroMovimientosInsumos.getInstancia();
        SectorInsumos deposito = new SectorInsumos("Depósito", registro);
        SectorInsumos consultorio = new SectorInsumos("Consultorios", RegistroMovimientosInsumos.getInstancia());
        SectorInsumos laboratorio = new SectorInsumos("Laboratorio", registro);
        LocalDate hoy = LocalDate.of(2026, 11, 28);
        deposito.entrada("GUANTES-M", 100, hoy); // El saldo inicial también se registra como entrada.
        consultorio.salida("GUANTES-M", 24, hoy);
        laboratorio.entrada("REACTIVO-A", 15, hoy);
        try {
            laboratorio.salida("GUANTES-M", 90, hoy);
        } catch (IllegalArgumentException ex) {
            System.out.println("Salida inválida rechazada: " + ex.getMessage());
        }
        System.out.println("Saldo GUANTES-M: " + registro.saldo("GUANTES-M"));
        System.out.println("Movimientos de consultorios: " + registro.porSector("Consultorios"));
        System.out.println("Historial íntegro: " + registro.historial());
    }
}
