package com.sanadev.relatorios.web.dto;
import java.math.BigDecimal;
import java.time.LocalDate;
public record ResumoVendas(LocalDate inicio, LocalDate fim, String categoria, long quantidadeVendas, BigDecimal valorTotal, BigDecimal ticketMedio) {}
