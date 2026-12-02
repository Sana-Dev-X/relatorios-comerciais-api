package com.sanadev.relatorios.service;
import com.sanadev.relatorios.domain.*;
import com.sanadev.relatorios.repository.VendaRepository;
import com.sanadev.relatorios.web.dto.ResumoVendas;
import org.springframework.stereotype.Service;
import java.math.*;
import java.time.LocalDate;
import java.util.List;
@Service
public class VendaService {
    private final VendaRepository repository;
    public VendaService(VendaRepository repository) { this.repository = repository; }
    public List<Venda> consultar(LocalDate inicio, LocalDate fim, String categoria) {
        if (inicio == null || fim == null || inicio.isAfter(fim)) throw new RegraNegocioException("Período inválido: informe início anterior ou igual ao fim");
        return categoria == null || categoria.isBlank()
            ? repository.findByDataVendaBetweenAndStatusOrderByDataVendaAsc(inicio, fim, StatusVenda.FATURADO)
            : repository.findByDataVendaBetweenAndStatusAndCategoriaIgnoreCaseOrderByDataVendaAsc(inicio, fim, StatusVenda.FATURADO, categoria.trim());
    }
    public ResumoVendas resumo(LocalDate inicio, LocalDate fim, String categoria) {
        List<Venda> vendas = consultar(inicio, fim, categoria);
        BigDecimal total = vendas.stream().map(Venda::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal ticket = vendas.isEmpty() ? BigDecimal.ZERO : total.divide(BigDecimal.valueOf(vendas.size()), 2, RoundingMode.HALF_UP);
        return new ResumoVendas(inicio, fim, categoria == null ? "Todas" : categoria, vendas.size(), total, ticket);
    }
}
