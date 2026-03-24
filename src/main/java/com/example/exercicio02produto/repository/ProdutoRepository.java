package com.example.exercicio02produto.repository;

import com.example.exercicio02produto.model.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {
}


