import java.time.LocalDate;

public final class SectorInsumos {
    private final String nombre;
    private final RegistroMovimientosInsumos registro;
    public SectorInsumos(String nombre, RegistroMovimientosInsumos registro) {
        this.nombre = nombre;
        this.registro = registro;
    }
    public MovimientoInsumo entrada(String codigo, int cantidad, LocalDate fecha) {
        return registro.registrar(codigo, TipoMovimiento.ENTRADA, cantidad, nombre, fecha);
    }
    public MovimientoInsumo salida(String codigo, int cantidad, LocalDate fecha) {
        return registro.registrar(codigo, TipoMovimiento.SALIDA, cantidad, nombre, fecha);
    }
}
