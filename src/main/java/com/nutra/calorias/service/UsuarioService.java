package com.nutra.calorias.service;

import com.nutra.calorias.dto.UsuarioRequestDTO;
import com.nutra.calorias.dto.UsuarioResponseDTO;
import com.nutra.calorias.model.Usuario;
import com.nutra.calorias.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioResponseDTO salvar(UsuarioRequestDTO dto) {
        Usuario usuario = Usuario.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .peso(dto.getPeso())
                .altura(dto.getAltura())
                .idade(dto.getIdade())
                .sexo(dto.getSexo())
                .nivelAtividade(dto.getNivelAtividade())
                .metaCalorica(dto.getMetaCalorica())
                .build();
        Usuario salvo = usuarioRepository.save(usuario);
        return toDTO(salvo);
    }

    public UsuarioResponseDTO buscarPorId(Long id) {
        return toDTO(buscarEntidade(id));
    }

    public List<UsuarioResponseDTO> listarTodos() {
        return usuarioRepository.findAll().stream().map(this::toDTO).toList();
    }

    public void deletar(Long id) {
        usuarioRepository.deleteById(id);
    }

    public double calcularTMB(Long id) {
        Usuario u = buscarEntidade(id);
        if (u.getSexo().equalsIgnoreCase("M")) {
            return 88.36 + (13.4 * u.getPeso()) + (4.8 * u.getAltura()) - (5.7 * u.getIdade());
        } else {
            return 447.6 + (9.2 * u.getPeso()) + (3.1 * u.getAltura()) - (4.3 * u.getIdade());
        }
    }

    public double calcularTDEE(Long id) {
        Usuario u = buscarEntidade(id);
        double tmb = calcularTMB(id);
        return switch (u.getNivelAtividade().toLowerCase()) {
            case "sedentario"    -> tmb * 1.2;
            case "leve"         -> tmb * 1.375;
            case "moderado"     -> tmb * 1.55;
            case "intenso"      -> tmb * 1.725;
            default             -> tmb * 1.9;
        };
    }
    public Usuario buscarEntidade(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new com.nutra.calorias.exceptions.ResourceNotFoundException("Usuário não encontrado com id: " + id));
    }

    private UsuarioResponseDTO toDTO(Usuario u) {
        return UsuarioResponseDTO.builder()
                .id(u.getId())
                .nome(u.getNome())
                .email(u.getEmail())
                .peso(u.getPeso())
                .altura(u.getAltura())
                .idade(u.getIdade())
                .sexo(u.getSexo())
                .nivelAtividade(u.getNivelAtividade())
                .metaCalorica(u.getMetaCalorica())
                .tmb(calcularTMB(u.getId()))
                .tdee(calcularTDEE(u.getId()))
                .build();
    }
    public UsuarioResponseDTO atualizar(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = buscarEntidade(id);
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setPeso(dto.getPeso());
        usuario.setAltura(dto.getAltura());
        usuario.setIdade(dto.getIdade());
        usuario.setSexo(dto.getSexo());
        usuario.setNivelAtividade(dto.getNivelAtividade());
        usuario.setMetaCalorica(dto.getMetaCalorica());
        return toDTO(usuarioRepository.save(usuario));
    }
}