package com.sanadev.relatorios.web.dto;
import com.sanadev.relatorios.domain.Venda;
import java.math.BigDecimal;
import java.time.LocalDate;
public class ItemRelatorio {
    private final String numeroPedido, cliente, vendedor, categoria;
    private final LocalDate dataVenda;
    private final BigDecimal valor;
    public ItemRelatorio(Venda v) { numeroPedido = v.getNumeroPedido(); cliente = v.getCliente(); vendedor = v.getVendedor(); categoria = v.getCategoria(); dataVenda = v.getDataVenda(); valor = v.getValor(); }
    public String getNumeroPedido() { return numeroPedido; }
    public String getCliente() { return cliente; }
    public String getVendedor() { return vendedor; }
    public String getCategoria() { return categoria; }
    public LocalDate getDataVenda() { return dataVenda; }
    public BigDecimal getValor() { return valor; }
}
