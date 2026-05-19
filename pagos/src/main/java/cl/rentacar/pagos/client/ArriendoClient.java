package cl.rentacar.pagos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "arriendo-client", url = "http://localhost:8088/api/arriendos")
public interface ArriendoClient {

    @GetMapping("/{id}")
    ArriendoDTO obtenerArriendoPorId(@PathVariable("id") Long id);
}
