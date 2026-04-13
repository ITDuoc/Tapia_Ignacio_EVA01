package com.tapia_Ignacio.eva01.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tapia_Ignacio.eva01.model.Incidencia;
import com.tapia_Ignacio.eva01.service.IncidenciaService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("api/v1/incidencias")
public class IncidenciaController {
    @Autowired
    private IncidenciaService incidenciaService;

    @GetMapping
    public List<Incidencia>getIncidencias(){
        return incidenciaService.readAll();
    }

    @PostMapping
    public ResponseEntity<?> postIncidencia(@Valid @RequestBody Incidencia incidencia){
        Incidencia inci=incidenciaService.create(incidencia);
        if(inci!=null){
            return ResponseEntity.status(HttpStatus.CREATED).body("Incidencia registrada");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No se puede registrar");
    }    
    
}
