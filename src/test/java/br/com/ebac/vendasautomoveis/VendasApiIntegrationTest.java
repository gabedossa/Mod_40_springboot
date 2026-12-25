package br.com.ebac.vendasautomoveis;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class VendasApiIntegrationTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void fluxoCompletoDeMarcaECarro() throws Exception {
        String marcaId = mvc.perform(post("/api/marcas").contentType(MediaType.APPLICATION_JSON).content("""
                        {"nome":"Toyota","anoFundacao":1937,"modelos":["Corolla","Hilux"]}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.modelos.length()").value(2))
                .andReturn().getResponse().getContentAsString().replaceAll(".*\"id\":(\\d+).*", "$1");

        mvc.perform(post("/api/carros").contentType(MediaType.APPLICATION_JSON).content("""
                        {"marcaId":%s,"modelo":"Corolla","anoFabricacao":2020,
                         "nomeProprietarioAnterior":"João Silva","precoVenda":98500.00}
                        """.formatted(marcaId)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.marca.nome").value("Toyota"))
                .andExpect(jsonPath("$.precoVenda").value(98500.00));

        // modelo que não pertence à marca
        mvc.perform(post("/api/carros").contentType(MediaType.APPLICATION_JSON).content("""
                        {"marcaId":%s,"modelo":"Civic","anoFabricacao":2020,"precoVenda":80000}
                        """.formatted(marcaId)))
                .andExpect(status().isUnprocessableContent());

        // validação de campos
        mvc.perform(post("/api/carros").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erros.precoVenda").exists());

        mvc.perform(get("/api/carros").param("marcaId", marcaId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        // marca com carros não pode ser removida
        mvc.perform(delete("/api/marcas/" + marcaId)).andExpect(status().isUnprocessableContent());

        mvc.perform(get("/api/carros/999")).andExpect(status().isNotFound());
    }
}
