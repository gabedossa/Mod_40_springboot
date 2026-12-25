package br.com.ebac.vendasautomoveis.controller;

import br.com.ebac.vendasautomoveis.dto.CarroRequest;
import br.com.ebac.vendasautomoveis.dto.CarroResponse;
import br.com.ebac.vendasautomoveis.service.CarroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/api/carros")
@RequiredArgsConstructor
public class CarroController {

    private final CarroService carroService;

    @GetMapping
    public List<CarroResponse> listar(@RequestParam(required = false) Long marcaId) {
        return carroService.listar(marcaId);
    }

    @GetMapping("/{id}")
    public CarroResponse buscar(@PathVariable Long id) {
        return carroService.buscar(id);
    }

    @PostMapping
    public ResponseEntity<CarroResponse> criar(@Valid @RequestBody CarroRequest request) {
        CarroResponse criado = carroService.criar(request);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(criado.id()).toUri();
        return ResponseEntity.created(uri).body(criado);
    }

    @PutMapping("/{id}")
    public CarroResponse atualizar(@PathVariable Long id, @Valid @RequestBody CarroRequest request) {
        return carroService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        carroService.remover(id);
    }
}
