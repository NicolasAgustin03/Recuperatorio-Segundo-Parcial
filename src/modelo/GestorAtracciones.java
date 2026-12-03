/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import interfaces.Persistencia;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Nicolas
 */
public class GestorAtracciones {
    
    private List<Atraccion> atracciones;
    private Persistencia<Atraccion> persistencia;   

    
    public GestorAtracciones(Persistencia<Atraccion> persistencia) {
        this.persistencia = persistencia;
        this.atracciones = persistencia.cargar();
    }

    public List<Atraccion> getAtracciones() {
        return new ArrayList<>(this.atracciones);
    }

    
    public boolean agregar(Atraccion atraccion) {
        if (this.atracciones.contains(atraccion)) {
            return false;
        }
        this.atracciones.add(atraccion);
        this.persistencia.guardar(this.atracciones);
        return true;
    }

    
    public boolean modificar(Atraccion atraccion) {
        int indice = this.atracciones.indexOf(atraccion);

        if (indice == -1) {
            return false;
        }
        this.atracciones.set(indice, atraccion);
        this.persistencia.guardar(this.atracciones);
        return true;
    }

    public boolean eliminar(Atraccion atraccion) {
        if (this.atracciones.remove(atraccion)) {
            this.persistencia.guardar(this.atracciones);
            return true;
        }
        return false;
    }

    public static final long ALTA_CAPACIDAD = 50L;

    
    public List<Atraccion> getAtraccionesAltaCapacidad() {
        List<Atraccion> resultado = new ArrayList<>();

        for (Atraccion a : this.atracciones) {
            if (a.getCapacidadMaxima()> ALTA_CAPACIDAD) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    public double getCostoTotalMantenimiento() {
        
        if (this.atracciones.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Atraccion a : this.atracciones) {
            total += a.getCostoMantenimientoMensual();
        }
        return total;
    }
    
}
