package com.tapia_Ignacio.eva01.model;

import java.util.concurrent.atomic.AtomicInteger;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Incidencia {
    private static final AtomicInteger contador =new AtomicInteger(1);
    private int id;
    @NotBlank(message="Proporcione una descripcion del problema")
    private String descripcion;

    @NotBlank(message="Falta el estado de la incidencia")
    private String estado;

    @NotBlank(message="Proporcione el nivel de prioridad")
    @Min(value=0,message="El nivel debe ser un numero positivo")
    @Max(value=100,message="El nivel no puede ser mayor que 100")
    private int nivel;

    @NotBlank(message="Identifique al usuario que reporta el problema")
    private String usuario;

    @NotBlank(message="Ingrese la fecha de la incidencia")
    private String fecha;

    public Incidencia(String descripcion, String estado,int nivel,String usuario,String fecha){
        this.id=contador.getAndIncrement();
        this.descripcion=descripcion;
        this.estado=estado;
        this.nivel=nivel;
        this.usuario=usuario;
        this.fecha=fecha;  
    }
}
