package br.com.ebac.vendasautomoveis.service;

import br.com.ebac.vendasautomoveis.dto.MarcaRequest;
import br.com.ebac.vendasautomoveis.dto.MarcaResponse;
import br.com.ebac.vendasautomoveis.exception.RecursoNaoEncontradoException;
import br.com.ebac.vendasautomoveis.exception.RegraNegocioException;
import br.com.ebac.vendasautomoveis.model.Marca;
import br.com.ebac.vendasautomoveis.repository.CarroRepository;
import br.com.ebac.vendasautomoveis.repository.MarcaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarcaService {

    private final MarcaRepository marcaRepository;
    private final CarroRepository carroRepository;

    @Transactional(readOnly = true)
    public List<MarcaResponse> listar() {
        return marcaRepository.findAll().stream().map(MarcaResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public MarcaResponse buscar(Long id) {
        return MarcaResponse.from(buscarEntidade(id));
    }

    @Transactional
    public MarcaResponse criar(MarcaRequest request) {
        if (marcaRepository.existsByNomeIgnoreCase(request.nome())) {
            throw new RegraNegocioException("Já existe uma marca com o nome '" + request.nome() + "'");
        }
        Marca marca = new Marca();
        aplicar(marca, request);
        return MarcaResponse.from(marcaRepository.save(marca));
    }

    @Transactional
    public MarcaResponse atualizar(Long id, MarcaRequest request) {
        Marca marca = buscarEntidade(id);
        if (marcaRepository.existsByNomeIgnoreCaseAndIdNot(request.nome(), id)) {
            throw new RegraNegocioException("Já existe uma marca com o nome '" + request.nome() + "'");
        }
        aplicar(marca, request);
        return MarcaResponse.from(marca);
    }

    @Transactional
    public void remover(Long id) {
        Marca marca = buscarEntidade(id);
        if (carroRepository.existsByMarcaId(id)) {
            throw new RegraNegocioException("A marca possui carros cadastrados e não pode ser removida");
        }
        marcaRepository.delete(marca);
    }

    Marca buscarEntidade(Long id) {
        return marcaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Marca " + id + " não encontrada"));
    }

    private void aplicar(Marca marca, MarcaRequest request) {
        marca.setNome(request.nome().trim());
        marca.setAnoFundacao(request.anoFundacao());
        marca.getModelos().clear();
        if (request.modelos() != null) {
            request.modelos().stream().map(String::trim).distinct().forEach(marca.getModelos()::add);
        }
    }
}
