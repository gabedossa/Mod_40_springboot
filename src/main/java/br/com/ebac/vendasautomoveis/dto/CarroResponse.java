package br.com.ebac.vendasautomoveis.dto;

import br.com.ebac.vendasautomoveis.model.Carro;

import java.math.BigDecimal;

public record CarroResponse(
        Long id,
        MarcaResumo marca,
        String modelo,
        Integer anoFabricacao,
        String nomeProprietarioAnterior,
        BigDecimal precoVenda
) {

    public record MarcaResumo(Long id, String nome) {
    }

    public static CarroResponse from(Carro carro) {
        return new CarroResponse(
                carro.getId(),
                new MarcaResumo(carro.getMarca().getId(), carro.getMarca().getNome()),
                carro.getModelo(),
                carro.getAnoFabricacao(),
                carro.getNomeProprietarioAnterior(),
                carro.getPrecoVenda());
    }
}
