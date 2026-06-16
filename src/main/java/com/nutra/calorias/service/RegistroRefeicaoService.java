package com.nutra.calorias.service;

import com.nutra.calorias.dto.RegistroRefeicaoRequestDTO;
import com.nutra.calorias.dto.RegistroRefeicaoResponseDTO;
import com.nutra.calorias.model.Alimento;
import com.nutra.calorias.model.RegistroRefeicao;
import com.nutra.calorias.model.Usuario;
import com.nutra.calorias.repository.RegistroRefeicaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RegistroRefeicaoService {

    private final RegistroRefeicaoRepository registroRepository;
    private final UsuarioService usuarioService;
    private final AlimentoService alimentoService;

    public RegistroRefeicaoResponseDTO salvar(RegistroRefeicaoRequestDTO dto) {
        Usuario usuario = usuarioService.buscarEntidade(dto.getUsuarioId());
        Alimento alimento = alimentoService.buscarEntidade(dto.getAlimentoId());

        double calorias = (alimento.getCaloriasPor100g() / 100) * dto.getQuantidadeGramas();

        RegistroRefeicao registro = RegistroRefeicao.builder()
                .usuario(usuario)
                .alimento(alimento)
                .quantidadeGramas(dto.getQuantidadeGramas())
                .data(dto.getData())
                .tipoRefeicao(dto.getTipoRefeicao())
                .caloriasConsumidas(calorias)
                .build();

        return toDTO(registroRepository.save(registro));
    }

    public List<RegistroRefeicaoResponseDTO> buscarPorDia(Long usuarioId, LocalDate data) {
        return registroRepository.findByUsuarioIdAndData(usuarioId, data)
                .stream().map(this::toDTO).toList();
    }

    public List<RegistroRefeicaoResponseDTO> buscarPorPeriodo(Long usuarioId, LocalDate inicio, LocalDate fim) {
        return registroRepository.findByUsuarioIdAndDataBetween(usuarioId, inicio, fim)
                .stream().map(this::toDTO).toList();
    }

    public double totalCaloriasDia(Long usuarioId, LocalDate data) {
        Double total = registroRepository.totalCaloriasPorDia(usuarioId, data);
        return total != null ? total : 0.0;
    }

    public void deletar(Long id) {
        registroRepository.deleteById(id);
    }

    private RegistroRefeicaoResponseDTO toDTO(RegistroRefeicao r) {
        return RegistroRefeicaoResponseDTO.builder()
                .id(r.getId())
                .usuarioId(r.getUsuario().getId())
                .usuarioNome(r.getUsuario().getNome())
                .alimentoId(r.getAlimento().getId())
                .alimentoNome(r.getAlimento().getNome())
                .quantidadeGramas(r.getQuantidadeGramas())
                .data(r.getData())
                .tipoRefeicao(r.getTipoRefeicao())
                .caloriasConsumidas(r.getCaloriasConsumidas())
                .build();
    }

    public RegistroRefeicaoResponseDTO salvar(RegistroRefeicaoRequestDTO dto) {
        Usuario usuario = usuarioService.buscarEntidade(dto.getUsuarioId());
        Alimento alimento = alimentoService.buscarEntidade(dto.getAlimentoId());

        double quantidadeEmGramas;

        if (alimento.getTipo().equals("BEBIDA")) {
            // converte ml para gramas usando a densidade
            double densidade = alimento.getDensidadeGPorMl() != null ? alimento.getDensidadeGPorMl() : 1.0;
            quantidadeEmGramas = dto.getQuantidadeMl() * densidade;
        } else {
            quantidadeEmGramas = dto.getQuantidadeGramas();
        }

        double calorias = (alimento.getCaloriasPor100g() / 100) * quantidadeEmGramas;

        RegistroRefeicao registro = RegistroRefeicao.builder()
                .usuario(usuario)
                .alimento(alimento)
                .quantidadeGramas(quantidadeEmGramas)
                .data(dto.getData())
                .tipoRefeicao(dto.getTipoRefeicao())
                .caloriasConsumidas(calorias)
                .build();

        return toDTO(registroRepository.save(registro));
    }
}