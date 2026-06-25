package com.cadastro.produto.controllers;

import com.cadastro.produto.dtos.ProdutoDto;
import com.cadastro.produto.entities.ProdutoEntity;
import com.cadastro.produto.services.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class PageProdutoController {

    private final ProdutoService service;

    public PageProdutoController(ProdutoService service) {
        this.service = service;
    }


    @GetMapping("/produtos")
    public String getprodutos(){
        return "produtolista";
    }

    @GetMapping("/produtolista")
    public String produtolista(Model model){
        List<ProdutoDto> produtoDtos = service.listaProdutos();
        model.addAttribute("produtos",produtoDtos);
        return "produtolista";
    }

    @GetMapping("/produtoinserir")
    public String produtoinserir(Model model){
        model.addAttribute("produto", new ProdutoEntity());
        return "produtoinserir";
    }

    @GetMapping("/produtoatualizar/{id}")
    public String produtoatualizar(Model model, @PathVariable long id){
        ProdutoDto dto= service.obeterProdutoPorId(id);
        model.addAttribute("produto",dto);
        return "produtoatualizar";
    }
}
