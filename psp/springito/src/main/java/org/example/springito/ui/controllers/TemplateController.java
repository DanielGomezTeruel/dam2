package org.example.springito.ui.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/texto")
public class TemplateController {

    @RequestMapping("/{texto}")
    public String getTemplate(Model model, @PathVariable String texto){
        model.addAttribute("texto", texto);
        return "texto";
    }
}
