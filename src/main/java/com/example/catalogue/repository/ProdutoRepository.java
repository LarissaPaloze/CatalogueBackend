package com.example.catalogue.repository;
import com.example.catalogue.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProdutoRepository extends JpaRepository<Produto, String> {
}
