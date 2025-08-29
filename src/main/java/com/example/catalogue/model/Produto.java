package com.example.catalogue.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "produtos")
public class Produto {
    @Id
    private String id;
    private String nome;
    private Double preco;
    private String imagem;
    public Produto() {}
    public Produto(String id, String nome, Double preco, String imagem) {
        this.id = id; this.nome = nome; this.preco = preco; this.imagem =
                imagem;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }
    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }
}