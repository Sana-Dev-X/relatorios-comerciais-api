package com.sanadev.relatorios.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name = "vendas")
public class Venda {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "numero_pedido", nullable = false, unique = true, length = 50) private String numeroPedido;
    @Column(name = "data_venda", nullable = false) private LocalDate dataVenda;
    @Column(nullable = false, length = 120) private String cliente;
    @Column(nullable = false, length = 100) private String vendedor;
    @Column(nullable = false, length = 80) private String categoria;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal valor;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 20) private StatusVenda status;
    public Venda() {}
    public Venda(String numeroPedido, LocalDate dataVenda, String cliente, String vendedor, String categoria, BigDecimal valor, StatusVenda status) {
        this.numeroPedido = numeroPedido; this.dataVenda = dataVenda; this.cliente = cliente; this.vendedor = vendedor; this.categoria = categoria; this.valor = valor; this.status = status;
    }
    public Long getId() { return id; }
    public String getNumeroPedido() { return numeroPedido; }
    public LocalDate getDataVenda() { return dataVenda; }
    public String getCliente() { return cliente; }
    public String getVendedor() { return vendedor; }
    public String getCategoria() { return categoria; }
    public BigDecimal getValor() { return valor; }
    public StatusVenda getStatus() { return status; }
}
