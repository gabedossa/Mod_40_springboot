package br.com.ebac.vendasautomoveis.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record MarcaRequest(
        @NotBlank @Size(max = 100) String nome,
        @NotNull @Min(1800) @Max(2100) Integer anoFundacao,
        List<@NotBlank @Size(max = 100) String> modelos
) {
}
