package org.example.springito.ui.controllers;


import org.example.springito.data.UsuarioRepository;
import org.example.springito.data.mappers.UsuarioMapper;
import org.example.springito.domain.model.Usuario;
import org.example.springito.domain.usecases.auth.FindByCodigoActivacionUseCase;
import org.example.springito.domain.usecases.auth.RegisterUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
@RequestMapping("/activar")
public class ActivacionController {

    private final FindByCodigoActivacionUseCase findByCodigoActivacion;
    private final RegisterUseCase registerUseCase;

    public ActivacionController(FindByCodigoActivacionUseCase findByCodigoActivacion, RegisterUseCase registerUseCase) {
        this.findByCodigoActivacion = findByCodigoActivacion;
        this.registerUseCase = registerUseCase;
    }


    @GetMapping
    public String activar(@RequestParam String codigo, Model model) {

        Optional<Usuario> optUser = findByCodigoActivacion.findByCodigoActivacion(codigo);

        if (optUser.isEmpty()) {
            model.addAttribute("error", "no seas listillo");
            return "error";
        }

        registerUseCase.registerUsuario(optUser.get().withActivado(true));


        model.addAttribute("codigo", "usuario activado");
        return "activacion";

    }

}
