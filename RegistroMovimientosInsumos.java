import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class RegistroMovimientosInsumos {
    private static final RegistroMovimientosInsumos INSTANCIA = new RegistroMovimientosInsumos();
    private final List<MovimientoInsumo> movimientos = new ArrayList<>();
    private RegistroMovimientosInsumos() { }
    public static RegistroMovimientosInsumos getInstancia() { return INSTANCIA; }

    public synchronized MovimientoInsumo registrar(String codigo, TipoMovimiento tipo, int cantidad,
                                                     String sector, LocalDate fecha) {
        if (codigo == null || codigo.isBlank() || sector == null || sector.isBlank()
                || tipo == null || fecha == null || cantidad <= 0)
            throw new IllegalArgumentException("Datos válidos y cantidad positiva requeridos");
        if (tipo == TipoMovimiento.SALIDA && saldoActual(codigo) < cantidad)
            throw new IllegalArgumentException("La salida supera el saldo disponible de " + codigo);
        MovimientoInsumo movimiento = new MovimientoInsumo(codigo, tipo, cantidad, sector, fecha);
        movimientos.add(movimiento);
        return movimiento;
    }
    public synchronized int saldo(String codigo) { return saldoActual(codigo); }
    private int saldoActual(String codigo) {
        return movimientos.stream().filter(m -> m.codigoInsumo().equals(codigo))
                .mapToInt(m -> m.tipo() == TipoMovimiento.ENTRADA ? m.cantidad() : -m.cantidad()).sum();
    }
    public synchronized List<MovimientoInsumo> historial() { return List.copyOf(movimientos); }
    public synchronized List<MovimientoInsumo> porInsumo(String codigo) {
        return movimientos.stream().filter(m -> m.codigoInsumo().equals(codigo)).toList();
    }
    public synchronized List<MovimientoInsumo> porSector(String sector) {
        return movimientos.stream().filter(m -> m.sector().equalsIgnoreCase(sector)).toList();
    }
}
