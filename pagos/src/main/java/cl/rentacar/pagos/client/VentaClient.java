package cl.rentacar.pagos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "venta-client", url = "http://localhost:8085/api/ventas")
public interface VentaClient {

    @GetMapping("/{id}")
    VentaDTO obtenerVentaPorId(@PathVariable("id") Long id);
}
