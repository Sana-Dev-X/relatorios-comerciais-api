package com.sanadev.relatorios;
import com.sanadev.relatorios.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test")
class RelatoriosComerciaisTest {
    @Autowired VendaService vendas; @Autowired RelatorioService relatorios; @Autowired MockMvc mvc;
    private final LocalDate inicio = LocalDate.of(2026,1,1), fim = LocalDate.of(2026,12,31);
    @Test void exigeAutenticacao() throws Exception { mvc.perform(get("/api/relatorios/vendas/resumo").param("inicio", "2026-01-01").param("fim", "2026-12-31")).andExpect(status().isUnauthorized()); }
    @Test void calculaResumoSomenteComVendasFaturadas() {
        var resumo = vendas.resumo(inicio, fim, null);
        assertEquals(5, resumo.quantidadeVendas()); assertEquals(new BigDecimal("6101.40"), resumo.valorTotal());
    }
    @Test void filtraPorCategoria() {
        var equipamentos = vendas.consultar(inicio, fim, "Equipamentos");
        assertEquals(2, equipamentos.size()); assertTrue(equipamentos.stream().allMatch(v -> v.getCategoria().equals("Equipamentos")));
    }
    @Test void geraPdfReal() {
        byte[] pdf = relatorios.gerarPdf(inicio, fim, null);
        assertTrue(pdf.length > 500); assertEquals("%PDF", new String(pdf, 0, 4));
    }
    @Test void geraCsvComCabecalho() {
        String csv = new String(relatorios.gerarCsv(inicio, fim, null));
        assertTrue(csv.contains("Pedido;Data;Cliente")); assertTrue(csv.contains("PED-1001")); assertFalse(csv.contains("PED-1006"));
    }
    @Test void rejeitaPeriodoInvalido() { assertThrows(RegraNegocioException.class, () -> vendas.consultar(fim, inicio, null)); }
    @Test void endpointRetornaApplicationPdf() throws Exception {
        mvc.perform(get("/api/relatorios/vendas/pdf").with(httpBasic("admin", "admin123")).param("inicio", "2026-01-01").param("fim", "2026-12-31"))
            .andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_PDF));
    }
}
