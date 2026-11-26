package org.example.springito.ui;


import org.example.springito.domain.model.Cosa;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cosas")
public class CosaRestController {

    @GetMapping
    public List<Cosa> mostrarCosas(){
        return List.of(new Cosa(1, "awebo"), new Cosa());
    }
}
