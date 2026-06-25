package com.cadastro.produto.controllers;

import com.cadastro.produto.dtos.ProdutoDto;
import com.cadastro.produto.services.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping("/produtoinserir")
    public String produtoinserir(@Valid @ModelAttribute ("produto") ProdutoDto produtoDto, BindingResult bindingResult, RedirectAttributes redirectAttributes){

        if (bindingResult.hasErrors()){
            return "/produtoinserir";
        }

        service.produtosInserir(produtoDto);

        redirectAttributes.addFlashAttribute("mensagem", "Produto cadastrado com sucesso.");

        return "redirect:/produtolista";

    }

    @PostMapping("/produtoatualizar")
    public String produtosatualizar(Model model, @Valid @ModelAttribute ("produto") ProdutoDto produtoDto, BindingResult bindingResult, RedirectAttributes redirectAttributes){

        if (bindingResult.hasErrors()){
            return "produtoatualizar";
        }

        redirectAttributes.addFlashAttribute("mensagem", "Produto atualizado com sucesso.");
        service.produtosAtualizar(produtoDto);

        return "redirect:/produtolista";

    }

    @DeleteMapping("/produtoexcluir/{id}")
    public ResponseEntity<String> produtoexcluir(@PathVariable long id, RedirectAttributes redirectAttributes){
        service.excluir(id);
        return ResponseEntity.ok().body("Produto excluido com sucesso.");
    }
}
