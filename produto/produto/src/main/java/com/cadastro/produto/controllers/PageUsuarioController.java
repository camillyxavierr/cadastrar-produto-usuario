package com.cadastro.produto.controllers;

import com.cadastro.produto.dtos.UsuarioDto;
import com.cadastro.produto.services.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class PageUsuarioController {

    private final UsuarioService service;

    public PageUsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String getIndex(){
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String getLogin(){
        return "login";
    }

    @GetMapping("/home")
    public String getHome(){
        return "home";
    }

    @GetMapping("/usuariolista")
    public String getUsuarioLista(Model model){

        List<UsuarioDto> usuarioDtoLita = service.obterListaUsuarios();
        model.addAttribute("usuarios",usuarioDtoLita);
        return "usuariolista";

    }

    @GetMapping("/usuarioinserir")
    public String getUsuarioInserir(Model model){
        UsuarioDto dto = new UsuarioDto();
        model.addAttribute("usuario",dto);
        return "usuarioinserir";
    }

    @GetMapping("/usuarioatualizar/{id}")
    public String getUsuarioAtualizar(Model model, @PathVariable Long id){
        UsuarioDto dto = service.obterUsuarioPorId(id);
        model.addAttribute("usuario",dto);

        return "usuarioatualizar";
    }
}
