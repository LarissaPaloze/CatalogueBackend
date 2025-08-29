package com.example.catalogue.service;
import com.example.catalogue.model.Produto;
import com.example.catalogue.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    private final ProdutoRepository repo;
    public ProdutoService(ProdutoRepository repo) { this.repo = repo; }
    public List<Produto> getAll() { return repo.findAll(); }
    public Optional<Produto> getById(String id) { return repo.findById(id); }
    public Produto create(Produto p) { return repo.save(p); }
    public Produto update(String id, Produto p) {
        p.setId(id);
        return repo.save(p);
    }
    public void delete(String id) { repo.deleteById(id); }
}