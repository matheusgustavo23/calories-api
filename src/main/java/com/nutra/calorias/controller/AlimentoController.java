package com.nutra.calorias.controller;

import com.nutra.calorias.dto.AlimentoRequestDTO;
import com.nutra.calorias.dto.AlimentoResponseDTO;
import com.nutra.calorias.service.AlimentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/alimentos")
@RequiredArgsConstructor
@Tag(name = "Alimentos", description = "Gerenciamento de alimentos e informações nutricionais")
public class AlimentoController {

    private final AlimentoService alimentoService;

    @Operation(summary = "Cadastrar novo alimento")
    @PostMapping
    public ResponseEntity<AlimentoResponseDTO> criar(@Valid @RequestBody AlimentoRequestDTO dto) {
        return ResponseEntity.ok(alimentoService.salvar(dto));
    }

    @Operation(summary = "Listar todos os alimentos")
    @GetMapping
    public ResponseEntity<List<AlimentoResponseDTO>> listar() {
        return ResponseEntity.ok(alimentoService.listarTodos());
    }

    @Operation(summary = "Buscar alimento por ID")
    @GetMapping("/{id}")
    public ResponseEntity<AlimentoResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(alimentoService.buscarPorId(id));
    }

    @Operation(summary = "Buscar alimentos por nome")
    @GetMapping("/buscar")
    public ResponseEntity<List<AlimentoResponseDTO>> buscarPorNome(@RequestParam String nome) {
        return ResponseEntity.ok(alimentoService.buscarPorNome(nome));
    }

    @Operation(summary = "Atualizar alimento")
    @PutMapping("/{id}")
    public ResponseEntity<AlimentoResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody AlimentoRequestDTO dto) {
        return ResponseEntity.ok(alimentoService.atualizar(id, dto));
    }

    @Operation(summary = "Deletar alimento")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        alimentoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Listar bebidas")
    @GetMapping("/bebidas")
    public ResponseEntity<List<AlimentoResponseDTO>> listarBebidas() {
        return ResponseEntity.ok(alimentoService.buscarPorTipo("BEBIDA"));
    }

    @Operation(summary = "Listar alimentos sólidos")
    @GetMapping("/solidos")
    public ResponseEntity<List<AlimentoResponseDTO>> listarSolidos() {
        return ResponseEntity.ok(alimentoService.buscarPorTipo("SOLIDO"));
    }

}