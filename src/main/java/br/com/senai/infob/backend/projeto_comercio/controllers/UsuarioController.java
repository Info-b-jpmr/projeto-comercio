package br.com.senai.infob.backend.projeto_comercio.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;

import br.com.senai.infob.backend.projeto_comercio.models.Usuario;
import br.com.senai.infob.backend.projeto_comercio.services.UsuarioService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

public class UsuarioController {
    @Autowired 
    private UsuarioService usuarioService;

    @PostMapping("/cadastrar")
    public Usuario salvar(@RequestBody Usuario usuario){
        return usuarioService.salvar(usuario);
    }
}
