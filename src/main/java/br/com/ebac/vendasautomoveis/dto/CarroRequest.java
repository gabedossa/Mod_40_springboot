package br.com.ebac.vendasautomoveis.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CarroRequest(
        @NotNull Long marcaId,
        @NotBlank @Size(max = 100) String modelo,
        @NotNull @Min(1886) @Max(2100) Integer anoFabricacao,
        @Size(max = 150) String nomeProprietarioAnterior,
        @NotNull @DecimalMin("0.01") @Digits(integer = 10, fraction = 2) BigDecimal precoVenda
) {
}
