package cl.rentacar.pagos.client;

import lombok.Data;

@Data
public class VentaDTO {
    private Long idVenta;
    private Double precioVenta;
    private String estado;
    private Long idUsuario;
}
