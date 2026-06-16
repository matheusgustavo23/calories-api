package com.nutra.calorias.repository;

import com.nutra.calorias.model.Alimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AlimentoRepository extends JpaRepository<Alimento, Long> {
    List<Alimento> findByNomeContainingIgnoreCase(String nome);
    List<Alimento> findByTipo(String tipo);
}