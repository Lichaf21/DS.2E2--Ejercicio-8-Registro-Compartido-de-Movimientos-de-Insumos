import java.time.LocalDate;

public record MovimientoInsumo(String codigoInsumo, TipoMovimiento tipo, int cantidad,
                               String sector, LocalDate fecha) { }
