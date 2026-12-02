package com.sanadev.relatorios.repository;
import com.sanadev.relatorios.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface VendaRepository extends JpaRepository<Venda, Long> {
    List<Venda> findByDataVendaBetweenAndStatusOrderByDataVendaAsc(LocalDate inicio, LocalDate fim, StatusVenda status);
    List<Venda> findByDataVendaBetweenAndStatusAndCategoriaIgnoreCaseOrderByDataVendaAsc(LocalDate inicio, LocalDate fim, StatusVenda status, String categoria);
}
