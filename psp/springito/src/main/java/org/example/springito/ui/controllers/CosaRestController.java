package org.example.springito.ui.controllers;


import org.example.springito.domain.model.Cosa;
import org.example.springito.domain.usecases.cosa.AddCosaUseCase;
import org.example.springito.domain.usecases.cosa.GetAllCosasUseCase;
import org.example.springito.domain.usecases.cosa.GetCosaByIdUseCase;
import org.example.springito.ui.interceptors.RequiresAuth;
import org.example.springito.ui.model.CosaDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cosas")
public class CosaRestController {

    private final AddCosaUseCase addCosaUseCase;
    private final GetAllCosasUseCase getAllCosasUseCase;
    private final GetCosaByIdUseCase getCosaByIdUseCase;

    public CosaRestController(AddCosaUseCase addCosaUseCase, GetAllCosasUseCase getAllCosasUseCase, GetCosaByIdUseCase getCosaByIdUseCase) {
        this.addCosaUseCase = addCosaUseCase;
        this.getAllCosasUseCase = getAllCosasUseCase;
        this.getCosaByIdUseCase = getCosaByIdUseCase;
    }

    @GetMapping
    public List<Cosa> mostrarCosas(){
        return getAllCosasUseCase.getAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Cosa> getCosaById(@PathVariable Long id){
        Optional<Cosa> resultado = getCosaByIdUseCase.getCosaById(id);
        return resultado.map(cosa -> new ResponseEntity<>(cosa, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }


    @RequiresAuth
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cosa addCosa(@RequestBody CosaDTO cosa){
        return addCosaUseCase.newCosa(new Cosa(0L, cosa.nombre(), null));
    }

}
