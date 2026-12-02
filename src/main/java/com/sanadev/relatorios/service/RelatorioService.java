package com.sanadev.relatorios.service;
import com.sanadev.relatorios.domain.Venda;
import com.sanadev.relatorios.web.dto.*;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;
import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
@Service
public class RelatorioService {
    private final VendaService vendas;
    public RelatorioService(VendaService vendas) { this.vendas = vendas; }
    public byte[] gerarPdf(LocalDate inicio, LocalDate fim, String categoria) {
        try {
            List<Venda> dados = vendas.consultar(inicio, fim, categoria);
            ResumoVendas resumo = vendas.resumo(inicio, fim, categoria);
            InputStream template = getClass().getResourceAsStream("/reports/relatorio-vendas.jrxml");
            JasperReport report = JasperCompileManager.compileReport(template);
            Map<String, Object> params = new HashMap<>();
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            DecimalFormat moeda = new DecimalFormat("R$ #,##0.00");
            params.put("PERIODO", inicio.format(formato) + " a " + fim.format(formato));
            params.put("CATEGORIA", resumo.categoria() == null ? "Todas" : resumo.categoria());
            params.put("TOTAL", moeda.format(resumo.valorTotal()));
            params.put("TICKET", moeda.format(resumo.ticketMedio()));
            params.put("QUANTIDADE", resumo.quantidadeVendas() + " venda(s) faturada(s)");
            var itens = dados.stream().map(ItemRelatorio::new).toList();
            return JasperExportManager.exportReportToPdf(JasperFillManager.fillReport(report, params, new JRBeanCollectionDataSource(itens)));
        } catch (JRException ex) { throw new IllegalStateException("Falha ao gerar relatório PDF", ex); }
    }
    public byte[] gerarCsv(LocalDate inicio, LocalDate fim, String categoria) {
        StringBuilder csv = new StringBuilder("\uFEFFPedido;Data;Cliente;Vendedor;Categoria;Valor\n");
        vendas.consultar(inicio, fim, categoria).forEach(v -> csv.append(escape(v.getNumeroPedido())).append(';').append(v.getDataVenda()).append(';')
            .append(escape(v.getCliente())).append(';').append(escape(v.getVendedor())).append(';').append(escape(v.getCategoria())).append(';')
            .append(v.getValor().toPlainString().replace('.', ',')).append('\n'));
        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }
    private String escape(String value) { return "\"" + value.replace("\"", "\"\"") + "\""; }
}
