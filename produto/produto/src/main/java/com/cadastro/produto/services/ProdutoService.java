package com.cadastro.produto.services;

import com.cadastro.produto.dtos.ProdutoDto;
import com.cadastro.produto.entities.ProdutoEntity;
import com.cadastro.produto.repository.ProdutoRepository;
import com.cadastro.produto.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }


    public List<ProdutoDto> listaProdutos (){

        List<ProdutoDto> produtosDto = new ArrayList<>();
        List<ProdutoEntity> produtos = repository.findAll();

        for (ProdutoEntity produtoEntity: produtos) {
            produtosDto.add(converterEntityParaDto(produtoEntity));
        }

        return produtosDto;
    }

    public void produtosInserir(ProdutoDto produtoDto){
        repository.save(converterDtoParaEntity(produtoDto));
    }

    public ProdutoDto obeterProdutoPorId(long id){

        ProdutoDto produtoDto = new ProdutoDto();

        Optional<ProdutoEntity> produtosOP = repository.findById(id);

        if (produtosOP.isPresent()){
            produtoDto = converterEntityParaDto(produtosOP.get());
        }

        return produtoDto;

    }

    public void produtosAtualizar(ProdutoDto produtosDto){

        Optional<ProdutoEntity> produtosOP = repository.findById(produtosDto.getId());

        if (produtosOP.isPresent()){

            ProdutoEntity produtos = produtosOP.get();

            produtos.setNome(produtosDto.getNome());
            produtos.setDescricao(produtosDto.getDescricao());
            produtos.setPreco(produtosDto.getPreco());
            produtos.setEstoque(produtosDto.getEstoque());

            repository.save(produtos);
        }

    }

    public void excluir(long id){
        repository.deleteById(id);
    }



    private ProdutoDto converterEntityParaDto (ProdutoEntity produtos){

        ProdutoDto dto = new ProdutoDto();

        dto.setId(produtos.getId());
        dto.setNome(produtos.getNome());
        dto.setDescricao(produtos.getDescricao());
        dto.setPreco(produtos.getPreco());
        dto.setEstoque(produtos.getEstoque());

        return dto;

    }

    private ProdutoEntity converterDtoParaEntity(ProdutoDto dto){

        ProdutoEntity produtos = new ProdutoEntity();

        produtos.setNome(dto.getNome());
        produtos.setDescricao(dto.getDescricao());
        produtos.setPreco(dto.getPreco());
        produtos.setEstoque(dto.getEstoque());

        return produtos;
    }

}
