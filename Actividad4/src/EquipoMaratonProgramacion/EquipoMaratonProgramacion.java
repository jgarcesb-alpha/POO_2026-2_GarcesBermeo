/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EquipoMaratonProgramacion;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Garces
 */
public class EquipoMaratonProgramacion {
    String nombre;
    String universidad;
    String lenguajeProgramacion;
    int nIntegrantes;
    private List<Programador> programadores;

    public EquipoMaratonProgramacion(String nombre, String universidad, String lenguajeProgramacion, int nIntegrantes) {
        if (nIntegrantes < 2 || nIntegrantes > 3){
            throw new IllegalArgumentException("El Equipo puede tener entre 2 y 3 integrantes");
        }
        
        this.nombre = nombre;
        this.universidad = universidad;
        this.lenguajeProgramacion = lenguajeProgramacion;
        this.nIntegrantes = nIntegrantes;
        this.programadores = new ArrayList<>();
        
    }
    
    public boolean equipoCompleto(){
        return this.programadores.size() == this.nIntegrantes;
    }
    
    public void addProgramador(Programador p){
        if (equipoCompleto()){
            throw new IllegalStateException("Excepcion: equipo lleno");
        }
        this.programadores.add(p);
    }

    public int getTamanoMaximo() {
        return nIntegrantes;
    }

    public int getCantidadActual() {
        return programadores.size();
    }
    
    
    
}
