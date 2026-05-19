package cl.rentacar.pagos.client;

import lombok.Data;

@Data
public class ArriendoDTO {
    private Long idArriendo;
    private Double totalPago;
    private String estado;
    private Long idUsuario;
}
