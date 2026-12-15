package org.example.springito.ui.controllers;


import org.example.springito.data.UsuarioRepository;
import org.example.springito.data.mappers.UsuarioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/activar")
public class ActivacionController {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Autowired
    public ActivacionController(UsuarioRepository usuarioRepository, UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @GetMapping
    public String activar(@RequestParam String codigo, Model model) {

        var optUser = usuarioRepository.findByCodigoActivacion(codigo);

        if (optUser.isEmpty()) {
            model.addAttribute("error", "no seas listillo");
            return "error";
        }
        var usuario = usuarioMapper.toModel(optUser.get()).withActivado(true);

        usuarioRepository.save(usuarioMapper.toEntity(usuario));


        model.addAttribute("codigo", "usuario activado");
        return "activacion";

    }

}
