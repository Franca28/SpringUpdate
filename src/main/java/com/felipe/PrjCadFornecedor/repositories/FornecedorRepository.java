package com.felipe.PrjCadFornecedor.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.felipe.PrjCadFornecedor.entities.Fornecedor;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {
}
