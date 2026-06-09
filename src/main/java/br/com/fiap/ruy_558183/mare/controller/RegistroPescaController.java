package br.com.fiap.ruy_558183.mare.controller;

import br.com.fiap.ruy_558183.mare.dto.RegistroPescaDTO;
import br.com.fiap.ruy_558183.mare.service.RegistroPescaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registros-pesca")
@RequiredArgsConstructor
public class RegistroPescaController {

    private final RegistroPescaService registroService;

    // POST /api/registros-pesca -> 201 Created
    @PostMapping
    public ResponseEntity<RegistroPescaDTO> criar(@Valid @RequestBody RegistroPescaDTO dto) {
        RegistroPescaDTO criado = registroService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    // GET /api/registros-pesca -> 200 OK
    @GetMapping
    public ResponseEntity<List<RegistroPescaDTO>> listarTodos() {
        return ResponseEntity.ok(registroService.listarTodos());
    }

    // GET /api/registros-pesca/{id} -> 200 OK ou 404 Not Found
    @GetMapping("/{id}")
    public ResponseEntity<RegistroPescaDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(registroService.buscarPorId(id));
    }

    // PUT /api/registros-pesca/{id} -> 200 OK
    @PutMapping("/{id}")
    public ResponseEntity<RegistroPescaDTO> atualizar(@PathVariable Long id,
                                                      @Valid @RequestBody RegistroPescaDTO dto) {
        return ResponseEntity.ok(registroService.atualizar(id, dto));
    }

    // DELETE /api/registros-pesca/{id} -> 204 No Content
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        registroService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
