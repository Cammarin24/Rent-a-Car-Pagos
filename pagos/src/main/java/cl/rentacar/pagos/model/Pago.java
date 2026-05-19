package cl.rentacar.pagos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pago")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago")
    private Long idPago;

    @Column(name = "fecha_pago", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaPago;

    @Column(nullable = false)
    private Double monto;

    @Column(name = "metodo_pago", nullable = false, length = 50)
    private String metodoPago; // Ej: "Tarjeta de crédito", "Débito", "Transferencia", "Efectivo"

    @Column(nullable = false, length = 50)
    private String estado; // Ej: "Aprobado", "Rechazado", "Pendiente"

    // Tipo de operación que se está pagando
    @Column(name = "tipo_operacion", nullable = false, length = 20)
    private String tipoOperacion; // "ARRIENDO" o "VENTA"

    // ID de la operación asociada (id_arriendo o id_venta según tipoOperacion)
    @Column(name = "id_operacion", nullable = false)
    private Long idOperacion;

    // Referencia al usuario que realiza el pago
    @Column(name = "id_usuario", nullable = false)
    private Long idUsuario;
}
