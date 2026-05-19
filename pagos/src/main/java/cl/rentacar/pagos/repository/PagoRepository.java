package cl.rentacar.pagos.repository;

import cl.rentacar.pagos.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
    // Historial de pagos de un usuario
    List<Pago> findByIdUsuario(Long idUsuario);

    // Pagos por tipo de operación (ARRIENDO o VENTA)
    List<Pago> findByTipoOperacion(String tipoOperacion);

    // Pago de una operación específica (ej: todos los pagos del arriendo #5)
    List<Pago> findByTipoOperacionAndIdOperacion(String tipoOperacion, Long idOperacion);
}
