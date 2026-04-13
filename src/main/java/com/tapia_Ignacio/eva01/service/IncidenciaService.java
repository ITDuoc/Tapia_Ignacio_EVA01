package com.tapia_Ignacio.eva01.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tapia_Ignacio.eva01.model.Incidencia;
import com.tapia_Ignacio.eva01.model.IncidenciaDTO;
import com.tapia_Ignacio.eva01.repository.IncidenciaRepository;

@Service
public class IncidenciaService {
    @Autowired
    private IncidenciaRepository incidenciaRepository;

    public List<Incidencia> readAll(){
        return incidenciaRepository.readAll();
    }

    public Incidencia create(Incidencia incidencia){
        return incidenciaRepository.create(incidencia);
    }

    public void seed(){
        incidenciaRepository.seed();
    }

    public List<IncidenciaDTO> problemasUsuarios(){
        return incidenciaRepository.problemaUsuario();
    }
}
