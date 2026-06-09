package br.com.fiap.ruy_558183.mare.controller;

import br.com.fiap.ruy_558183.mare.dto.PescadorDTO;
import br.com.fiap.ruy_558183.mare.service.PescadorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pescadores")
@RequiredArgsConstructor
public class PescadorController {

    private final PescadorService pescadorService;

    // POST /api/pescadores -> 201 Created
    @PostMapping
    public ResponseEntity<PescadorDTO> criar(@Valid @RequestBody PescadorDTO dto) {
        PescadorDTO criado = pescadorService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    // GET /api/pescadores -> 200 OK
    @GetMapping
    public ResponseEntity<List<PescadorDTO>> listarTodos() {
        return ResponseEntity.ok(pescadorService.listarTodos());
    }

    // GET /api/pescadores/{id} -> 200 OK ou 404 Not Found
    @GetMapping("/{id}")
    public ResponseEntity<PescadorDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pescadorService.buscarPorId(id));
    }

    // PUT /api/pescadores/{id} -> 200 OK
    @PutMapping("/{id}")
    public ResponseEntity<PescadorDTO> atualizar(@PathVariable Long id,
                                                 @Valid @RequestBody PescadorDTO dto) {
        return ResponseEntity.ok(pescadorService.atualizar(id, dto));
    }

    // DELETE /api/pescadores/{id} -> 204 No Content
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pescadorService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
