package com.nutra.calorias.service;

import com.nutra.calorias.dto.AlimentoRequestDTO;
import com.nutra.calorias.dto.AlimentoResponseDTO;
import com.nutra.calorias.model.Alimento;
import com.nutra.calorias.repository.AlimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlimentoService {

    private final AlimentoRepository alimentoRepository;

    public AlimentoResponseDTO salvar(AlimentoRequestDTO dto) {
        Alimento alimento = Alimento.builder()
                .nome(dto.getNome())
                .caloriasPor100g(dto.getCaloriasPor100g())
                .proteinas(dto.getProteinas())
                .carboidratos(dto.getCarboidratos())
                .gorduras(dto.getGorduras())
                .fibras(dto.getFibras())
                .tipo(dto.getTipo())
                .densidadeGPorMl(dto.getDensidadeGPorMl() != null ? dto.getDensidadeGPorMl() : 1.0)
                .build();
        return toDTO(alimentoRepository.save(alimento));
    }

    public AlimentoResponseDTO buscarPorId(Long id) {
        return toDTO(buscarEntidade(id));
    }

    public List<AlimentoResponseDTO> listarTodos() {
        return alimentoRepository.findAll().stream().map(this::toDTO).toList();
    }

    public List<AlimentoResponseDTO> buscarPorNome(String nome) {
        return alimentoRepository.findByNomeContainingIgnoreCase(nome)
                .stream().map(this::toDTO).toList();
    }

    public void deletar(Long id) {
        alimentoRepository.deleteById(id);
    }

    public Alimento buscarEntidade(Long id) {
        return alimentoRepository.findById(id)
                .orElseThrow(() -> new com.nutra.calorias.exceptions.ResourceNotFoundException("Alimento não encontrado com id: " + id));
    }

    private AlimentoResponseDTO toDTO(Alimento a) {
        return AlimentoResponseDTO.builder()
                .id(a.getId())
                .nome(a.getNome())
                .caloriasPor100g(a.getCaloriasPor100g())
                .proteinas(a.getProteinas())
                .carboidratos(a.getCarboidratos())
                .gorduras(a.getGorduras())
                .fibras(a.getFibras())
                .tipo(a.getTipo())
                .densidadeGPorMl(a.getDensidadeGPorMl())
                .build();
    }

    public AlimentoResponseDTO atualizar(Long id, AlimentoRequestDTO dto) {
        Alimento alimento = buscarEntidade(id);
        alimento.setNome(dto.getNome());
        alimento.setCaloriasPor100g(dto.getCaloriasPor100g());
        alimento.setProteinas(dto.getProteinas());
        alimento.setCarboidratos(dto.getCarboidratos());
        alimento.setGorduras(dto.getGorduras());
        alimento.setFibras(dto.getFibras());
        alimento.setTipo(dto.getTipo());
        alimento.setDensidadeGPorMl(
                dto.getDensidadeGPorMl() != null ? dto.getDensidadeGPorMl() : 1.0
        );
        return toDTO(alimentoRepository.save(alimento));
    }

    public List<AlimentoResponseDTO> buscarPorTipo(String tipo) {
        return alimentoRepository.findByTipo(tipo)
                .stream().map(this::toDTO).toList();
    }

}