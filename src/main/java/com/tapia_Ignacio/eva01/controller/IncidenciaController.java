package com.tapia_Ignacio.eva01.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tapia_Ignacio.eva01.model.Incidencia;
import com.tapia_Ignacio.eva01.model.IncidenciaDTO;
import com.tapia_Ignacio.eva01.service.IncidenciaService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("api/v1/incidencias")
public class IncidenciaController {

    @Autowired
    private IncidenciaService incidenciaService;

    @GetMapping
    public List<Incidencia> getIncidencias(){
        return incidenciaService.readAll();
    }

    @PostMapping
    public ResponseEntity<?> postIncidencia(@Valid @RequestBody Incidencia incidencia){
        Incidencia inci = incidenciaService.create(incidencia);
        return ResponseEntity.status(HttpStatus.CREATED).body(inci);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id){
        Incidencia i = incidenciaService.findById(id);
        if(i == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        return ResponseEntity.ok(i);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody Incidencia incidencia){
        Incidencia i = incidenciaService.update(id, incidencia);
        if(i == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        return ResponseEntity.ok(i);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id){
        boolean eliminado = incidenciaService.delete(id);
        if(!eliminado){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        return ResponseEntity.ok("Eliminado");
    }


    //Filtro
    @GetMapping("/estado/{estado}")
    public List<Incidencia> buscarPorEstado(@PathVariable String estado){
        return incidenciaService.buscarPorEstado(estado);
    }

    //DTO
    @GetMapping("/reporte")
    public List<IncidenciaDTO> problemasUsuarios(){
        return incidenciaService.problemasUsuarios();
    }

    @PostMapping("/seed")
    public String seed(){
        incidenciaService.seed();
        return "Datos cargados";
    }
}
