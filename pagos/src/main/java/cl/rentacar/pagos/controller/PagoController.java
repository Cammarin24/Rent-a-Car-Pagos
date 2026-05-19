package cl.rentacar.pagos.controller;

import cl.rentacar.pagos.model.Pago;
import cl.rentacar.pagos.service.PagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final PagoService pagoService;

    @GetMapping
    public ResponseEntity<List<Pago>> listarPagos() {
        return ResponseEntity.ok(pagoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pago> obtenerPago(@PathVariable Long id) {
        Pago pago = pagoService.obtenerPorId(id);
        if (pago != null) {
            return ResponseEntity.ok(pago);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<Pago>> obtenerPagosPorUsuario(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(pagoService.obtenerPorUsuario(idUsuario));
    }

    @GetMapping("/tipo/{tipoOperacion}")
    public ResponseEntity<List<Pago>> obtenerPagosPorTipo(@PathVariable String tipoOperacion) {
        return ResponseEntity.ok(pagoService.obtenerPorTipoOperacion(tipoOperacion));
    }

    @GetMapping("/tipo/{tipoOperacion}/operacion/{idOperacion}")
    public ResponseEntity<List<Pago>> obtenerPagosPorOperacion(
            @PathVariable String tipoOperacion,
            @PathVariable Long idOperacion) {
        return ResponseEntity.ok(pagoService.obtenerPorOperacion(tipoOperacion, idOperacion));
    }

    @PostMapping
    public ResponseEntity<?> crearPago(@RequestBody Pago pago) {
        try {
            Pago nuevoPago = pagoService.registrarPago(pago);
            return new ResponseEntity<>(nuevoPago, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPago(@PathVariable Long id) {
        pagoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
