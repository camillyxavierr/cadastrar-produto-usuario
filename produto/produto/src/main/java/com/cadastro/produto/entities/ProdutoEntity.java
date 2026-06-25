package com.cadastro.produto.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "produtos")
public class ProdutoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "nome", nullable = false)
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
    private String nome;

    @Column(name = "descricao", nullable = false)
    @Size(min = 3, max = 255, message = "A descrição deve ter no máximo 255 caracteres")
    private String descricao;

    @Column(name = "preco", nullable = false)
    @PositiveOrZero(message = "O preço não pode ser negativo!")
    private Double preco;

    @Column(name = "estoque")
    @PositiveOrZero(message = "O estoque não pode ser negativo")
    private Integer estoque;

    public ProdutoEntity() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }
}
