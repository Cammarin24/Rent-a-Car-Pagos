package cl.rentacar.pagos.service;

import cl.rentacar.pagos.model.Pago;
import java.util.List;

public interface PagoService {
    List<Pago> obtenerTodos();
    Pago obtenerPorId(Long id);
    List<Pago> obtenerPorUsuario(Long idUsuario);
    List<Pago> obtenerPorTipoOperacion(String tipoOperacion);
    List<Pago> obtenerPorOperacion(String tipoOperacion, Long idOperacion);
    Pago registrarPago(Pago pago);
    void eliminar(Long id);
}
