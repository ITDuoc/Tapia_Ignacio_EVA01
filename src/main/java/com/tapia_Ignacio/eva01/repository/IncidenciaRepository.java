package com.tapia_Ignacio.eva01.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.tapia_Ignacio.eva01.model.Incidencia;
import com.tapia_Ignacio.eva01.model.IncidenciaDTO;

@Repository
public class IncidenciaRepository {
    List<Incidencia> problem = new ArrayList<>();
    public List<Incidencia> readAll(){
        return problem;
    }

    public Incidencia create(Incidencia incidencia) {
        incidencia.ad d(incidencia);
        return incidencia;
    }

    public List<IncidenciaDTO> problemaUsuario() {
        List<IncidenciaDTO> repo=new ArrayList<>();
        for (Incidencia p:problem){
            IncidenciaDTO probUsuario=new IncidenciaDTO(p.getUsuario(),p.getDescripcion(),p.getNivel());
        }
    return repo;
    }

    public void seed(){
        problem.add(new Incidencia("El programa se bloqueo","Activo",2,"Juanito23","12/03/2026"));
        problem.add(new Incidencia("El servidor no responde","Resuelto",2,"Ana12","02/04/2026"));
        problem.add(new Incidencia("Perdi mi cuenta","Resuelto",2,"JoseJose","09/04/2026"));
        problem.add(new Incidencia("No carga el sistema","Activo",2,"Nobody","10/04/2026"));
        problem.add(new Incidencia("No ve nada","Activo",2,"OtroJuan","12/04/2026"));
    }

}

