package br.com.ebac.vendasautomoveis.dto;

import br.com.ebac.vendasautomoveis.model.Marca;

import java.util.List;

public record MarcaResponse(Long id, String nome, Integer anoFundacao, List<String> modelos) {

    public static MarcaResponse from(Marca marca) {
        return new MarcaResponse(marca.getId(), marca.getNome(), marca.getAnoFundacao(),
                List.copyOf(marca.getModelos()));
    }
}
