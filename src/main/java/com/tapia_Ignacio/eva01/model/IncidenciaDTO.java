package com.tapia_Ignacio.eva01.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IncidenciaDTO {
    private String usuario;
    private String descripcion;
    private int nivel;
}
