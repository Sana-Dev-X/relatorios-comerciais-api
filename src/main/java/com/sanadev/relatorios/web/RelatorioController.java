package com.sanadev.relatorios.web;
import com.sanadev.relatorios.service.*;
import com.sanadev.relatorios.web.dto.ResumoVendas;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
@RestController @RequestMapping("/api/relatorios/vendas")
public class RelatorioController {
    private final VendaService vendas; private final RelatorioService relatorios;
    public RelatorioController(VendaService vendas, RelatorioService relatorios) { this.vendas = vendas; this.relatorios = relatorios; }
    @GetMapping("/resumo") public ResumoVendas resumo(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim, @RequestParam(required = false) String categoria) { return vendas.resumo(inicio, fim, categoria); }
    @GetMapping("/pdf") public ResponseEntity<byte[]> pdf(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim, @RequestParam(required = false) String categoria) {
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_PDF).header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=relatorio-vendas.pdf").body(relatorios.gerarPdf(inicio, fim, categoria));
    }
    @GetMapping("/csv") public ResponseEntity<byte[]> csv(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim, @RequestParam(required = false) String categoria) {
        return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=relatorio-vendas.csv").contentType(MediaType.parseMediaType("text/csv;charset=UTF-8")).body(relatorios.gerarCsv(inicio, fim, categoria));
    }
}
