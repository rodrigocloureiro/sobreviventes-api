package br.com.infnet.sobreviventesapi.api.controller;

import br.com.infnet.sobreviventesapi.api.dto.SobreviventeResponse;
import br.com.infnet.sobreviventesapi.service.SobreviventeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/sobreviventes")
@RequiredArgsConstructor
public class SobreviventeController {
    private final SobreviventeService sobreviventeService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<SobreviventeResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(sobreviventeService.buscarPorId(id));
    }

    @PatchMapping(value = "/{id}/infectado")
    public ResponseEntity<Void> infectar(@PathVariable Long id) {
        sobreviventeService.marcarComoInfectado(id);
        return ResponseEntity.noContent().build();
    }
}
