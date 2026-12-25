package br.com.ebac.vendasautomoveis.service;

import br.com.ebac.vendasautomoveis.dto.CarroRequest;
import br.com.ebac.vendasautomoveis.dto.CarroResponse;
import br.com.ebac.vendasautomoveis.exception.RecursoNaoEncontradoException;
import br.com.ebac.vendasautomoveis.exception.RegraNegocioException;
import br.com.ebac.vendasautomoveis.model.Carro;
import br.com.ebac.vendasautomoveis.model.Marca;
import br.com.ebac.vendasautomoveis.repository.CarroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarroService {

    private final CarroRepository carroRepository;
    private final MarcaService marcaService;

    @Transactional(readOnly = true)
    public List<CarroResponse> listar(Long marcaId) {
        List<Carro> carros = marcaId == null
                ? carroRepository.findAllByOrderByIdAsc()
                : carroRepository.findByMarcaId(marcaId);
        return carros.stream().map(CarroResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public CarroResponse buscar(Long id) {
        return CarroResponse.from(buscarEntidade(id));
    }

    @Transactional
    public CarroResponse criar(CarroRequest request) {
        Carro carro = new Carro();
        aplicar(carro, request);
        return CarroResponse.from(carroRepository.save(carro));
    }

    @Transactional
    public CarroResponse atualizar(Long id, CarroRequest request) {
        Carro carro = buscarEntidade(id);
        aplicar(carro, request);
        return CarroResponse.from(carro);
    }

    @Transactional
    public void remover(Long id) {
        carroRepository.delete(buscarEntidade(id));
    }

    private Carro buscarEntidade(Long id) {
        return carroRepository.findWithMarcaById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Carro " + id + " não encontrado"));
    }

    private void aplicar(Carro carro, CarroRequest request) {
        Marca marca = marcaService.buscarEntidade(request.marcaId());
        String modelo = request.modelo().trim();
        if (!marca.getModelos().isEmpty() && marca.getModelos().stream().noneMatch(modelo::equalsIgnoreCase)) {
            throw new RegraNegocioException(
                    "O modelo '" + modelo + "' não pertence à marca " + marca.getNome() + ". Modelos: " + marca.getModelos());
        }
        if (request.anoFabricacao() < marca.getAnoFundacao()) {
            throw new RegraNegocioException("O ano de fabricação não pode ser anterior à fundação da marca ("
                    + marca.getAnoFundacao() + ")");
        }
        carro.setMarca(marca);
        carro.setModelo(modelo);
        carro.setAnoFabricacao(request.anoFabricacao());
        carro.setNomeProprietarioAnterior(request.nomeProprietarioAnterior());
        carro.setPrecoVenda(request.precoVenda());
    }
}
