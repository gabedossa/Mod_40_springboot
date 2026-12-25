package br.com.ebac.vendasautomoveis.repository;

import br.com.ebac.vendasautomoveis.model.Carro;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CarroRepository extends JpaRepository<Carro, Long> {

    @EntityGraph(attributePaths = "marca")
    List<Carro> findAllByOrderByIdAsc();

    @EntityGraph(attributePaths = "marca")
    List<Carro> findByMarcaId(Long marcaId);

    @EntityGraph(attributePaths = "marca")
    Optional<Carro> findWithMarcaById(Long id);

    boolean existsByMarcaId(Long marcaId);
}
