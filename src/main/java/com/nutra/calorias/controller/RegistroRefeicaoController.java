package com.nutra.calorias.controller;

import com.nutra.calorias.dto.RegistroRefeicaoRequestDTO;
import com.nutra.calorias.dto.RegistroRefeicaoResponseDTO;
import com.nutra.calorias.service.RegistroRefeicaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/registros")
@RequiredArgsConstructor
@Tag(name = "Registros de Refeição", description = "Registro e consulta de refeições e calorias consumidas")
public class RegistroRefeicaoController {

    private final RegistroRefeicaoService registroService;

    @Operation(summary = "Registrar nova refeição")
    @PostMapping
    public ResponseEntity<RegistroRefeicaoResponseDTO> criar(@Valid @RequestBody RegistroRefeicaoRequestDTO dto) {
        return ResponseEntity.ok(registroService.salvar(dto));
    }

    @Operation(summary = "Buscar refeições de hoje")
    @GetMapping("/usuario/{usuarioId}/hoje")
    public ResponseEntity<List<RegistroRefeicaoResponseDTO>> buscarHoje(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(registroService.buscarPorDia(usuarioId, LocalDate.now()));
    }

    @Operation(summary = "Buscar refeições por data específica")
    @GetMapping("/usuario/{usuarioId}/data/{data}")
    public ResponseEntity<List<RegistroRefeicaoResponseDTO>> buscarPorData(
            @PathVariable Long usuarioId,
            @PathVariable LocalDate data) {
        return ResponseEntity.ok(registroService.buscarPorDia(usuarioId, data));
    }

    @Operation(summary = "Buscar refeições por período")
    @GetMapping("/usuario/{usuarioId}/periodo")
    public ResponseEntity<List<RegistroRefeicaoResponseDTO>> buscarPorPeriodo(
            @PathVariable Long usuarioId,
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fim) {
        return ResponseEntity.ok(registroService.buscarPorPeriodo(usuarioId, inicio, fim));
    }

    @Operation(summary = "Total de calorias consumidas hoje")
    @GetMapping("/usuario/{usuarioId}/calorias/hoje")
    public ResponseEntity<Double> totalCaloriasHoje(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(registroService.totalCaloriasDia(usuarioId, LocalDate.now()));
    }

    @Operation(summary = "Total de calorias por data específica")
    @GetMapping("/usuario/{usuarioId}/calorias/data/{data}")
    public ResponseEntity<Double> totalCaloriasPorData(
            @PathVariable Long usuarioId,
            @PathVariable LocalDate data) {
        return ResponseEntity.ok(registroService.totalCaloriasDia(usuarioId, data));
    }

    @Operation(summary = "Deletar registro de refeição")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        registroService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}