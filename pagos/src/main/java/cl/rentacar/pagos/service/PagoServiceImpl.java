package cl.rentacar.pagos.service;

import cl.rentacar.pagos.client.ArriendoClient;
import cl.rentacar.pagos.client.ArriendoDTO;
import cl.rentacar.pagos.client.VentaClient;
import cl.rentacar.pagos.client.VentaDTO;
import cl.rentacar.pagos.model.Pago;
import cl.rentacar.pagos.repository.PagoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PagoServiceImpl implements PagoService {

    private final PagoRepository pagoRepository;
    private final ArriendoClient arriendoClient; // Puente hacia Arriendos (8085)
    private final VentaClient ventaClient;       // Puente hacia Ventas (8085)

    @Override
    public List<Pago> obtenerTodos() {
        return pagoRepository.findAll();
    }

    @Override
    public Pago obtenerPorId(Long id) {
        return pagoRepository.findById(id).orElse(null);
    }

    @Override
    public List<Pago> obtenerPorUsuario(Long idUsuario) {
        return pagoRepository.findByIdUsuario(idUsuario);
    }

    @Override
    public List<Pago> obtenerPorTipoOperacion(String tipoOperacion) {
        return pagoRepository.findByTipoOperacion(tipoOperacion.toUpperCase());
    }

    @Override
    public List<Pago> obtenerPorOperacion(String tipoOperacion, Long idOperacion) {
        return pagoRepository.findByTipoOperacionAndIdOperacion(tipoOperacion.toUpperCase(), idOperacion);
    }

    @Override
    public Pago registrarPago(Pago pago) {
        try {
            String tipo = pago.getTipoOperacion().toUpperCase();

            if (tipo.equals("ARRIENDO")) {
                // 1a. Validar que el Arriendo exista y esté vigente
                ArriendoDTO arriendo = arriendoClient.obtenerArriendoPorId(pago.getIdOperacion());
                if (arriendo == null) {
                    throw new RuntimeException("No se puede registrar el pago: el arriendo con id "
                            + pago.getIdOperacion() + " no existe.");
                }
                if (!"Vigente".equalsIgnoreCase(arriendo.getEstado())) {
                    throw new RuntimeException("No se puede registrar el pago: el arriendo no está vigente (estado: "
                            + arriendo.getEstado() + ").");
                }
                // Usar el monto del arriendo si no se especificó
                if (pago.getMonto() == null) {
                    pago.setMonto(arriendo.getTotalPago());
                }

            } else if (tipo.equals("VENTA")) {
                // 1b. Validar que la Venta exista y esté completada
                VentaDTO venta = ventaClient.obtenerVentaPorId(pago.getIdOperacion());
                if (venta == null) {
                    throw new RuntimeException("No se puede registrar el pago: la venta con id "
                            + pago.getIdOperacion() + " no existe.");
                }
                if (!"Completada".equalsIgnoreCase(venta.getEstado())) {
                    throw new RuntimeException("No se puede registrar el pago: la venta no está en estado Completada (estado: "
                            + venta.getEstado() + ").");
                }
                // Usar el precio de la venta si no se especificó
                if (pago.getMonto() == null) {
                    pago.setMonto(venta.getPrecioVenta());
                }

            } else {
                throw new RuntimeException("Tipo de operación inválido: '" + tipo
                        + "'. Los valores permitidos son: ARRIENDO o VENTA.");
            }

            // 2. Establecer valores por defecto y guardar
            pago.setTipoOperacion(tipo);
            pago.setFechaPago(new Date());
            pago.setEstado("Aprobado");
            return pagoRepository.save(pago);

        } catch (RuntimeException e) {
            throw new RuntimeException("Error al procesar el pago: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(Long id) {
        pagoRepository.deleteById(id);
    }
}
