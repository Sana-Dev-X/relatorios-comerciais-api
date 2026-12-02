package com.sanadev.relatorios.config;
import com.sanadev.relatorios.domain.*;
import com.sanadev.relatorios.repository.VendaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Configuration
public class DataInitializer {
    @Bean CommandLineRunner seed(VendaRepository repository) {
        return args -> {
            if (repository.count() > 0) return;
            repository.saveAll(List.of(
                new Venda("PED-1001", LocalDate.of(2026,1,12), "Mercado Boa Vista", "Ana Souza", "Equipamentos", new BigDecimal("1890.00"), StatusVenda.FATURADO),
                new Venda("PED-1002", LocalDate.of(2026,1,18), "Padaria Estrela", "Carlos Lima", "Suprimentos", new BigDecimal("460.50"), StatusVenda.FATURADO),
                new Venda("PED-1003", LocalDate.of(2026,2,5), "Tech Comercial", "Ana Souza", "Equipamentos", new BigDecimal("2350.00"), StatusVenda.FATURADO),
                new Venda("PED-1004", LocalDate.of(2026,2,20), "Casa Modelo", "Beatriz Reis", "Serviços", new BigDecimal("780.00"), StatusVenda.FATURADO),
                new Venda("PED-1005", LocalDate.of(2026,3,8), "Mercado Boa Vista", "Carlos Lima", "Suprimentos", new BigDecimal("620.90"), StatusVenda.FATURADO),
                new Venda("PED-1006", LocalDate.of(2026,3,10), "Cliente Cancelamento", "Beatriz Reis", "Serviços", new BigDecimal("999.00"), StatusVenda.CANCELADO)
            ));
        };
    }
}
