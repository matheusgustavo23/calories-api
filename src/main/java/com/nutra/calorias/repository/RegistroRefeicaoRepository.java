package com.nutra.calorias.repository;

import com.nutra.calorias.model.RegistroRefeicao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface RegistroRefeicaoRepository extends JpaRepository<RegistroRefeicao, Long> {

    List<RegistroRefeicao> findByUsuarioIdAndData(Long usuarioId, LocalDate data);

    List<RegistroRefeicao> findByUsuarioIdAndDataBetween(Long usuarioId, LocalDate inicio, LocalDate fim);

    @Query("SELECT SUM(r.caloriasConsumidas) FROM RegistroRefeicao r WHERE r.usuario.id = :usuarioId AND r.data = :data")
    Double totalCaloriasPorDia(Long usuarioId, LocalDate data);
}