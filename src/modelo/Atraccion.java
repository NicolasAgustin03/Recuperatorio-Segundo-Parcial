/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import excepciones.DatoInvalidoException;
import java.io.Serializable;

/**
 *
 * @author Nicolas
 */
public abstract class Atraccion implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private final int idAtraccion;
    private String nombre;
    private int capacidadMaxima;
    private int costoMantenimientoMensual;      
    private int añoInstalacion;
    private Fabricante fabricante;

    
    public Atraccion(int idAtraccion, String nombre, int capacidadMaxima, int costoMantenimientoMensual, int añoInstalacion, Fabricante fabricante) throws DatoInvalidoException {
        if (idAtraccion <= 0) {
            throw new DatoInvalidoException("El id de la atraccion debe ser mayor a 0.");
        }
        this.idAtraccion = idAtraccion;
        this.setNombre(nombre);
        this.setCapacidadMaxima(capacidadMaxima);
        this.setCostoMantenimientoMensual(costoMantenimientoMensual);
        this.setAñoInstalacion(añoInstalacion);
        this.setFabricante(fabricante);
    }

    public int getIdAtraccion() {
        return idAtraccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.isEmpty()) {
            throw new DatoInvalidoException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    public long getCapacidadMaxima() {
        return capacidadMaxima;
    }
    

    public void setCapacidadMaxima(int capacidadMaxima) throws DatoInvalidoException {
        if (capacidadMaxima <= 0) {
            throw new DatoInvalidoException("La capacidad maxima debe ser mayor a 0.");
        }
        this.capacidadMaxima = capacidadMaxima;
    }

    public double getCostoMantenimientoMensual() {
        return costoMantenimientoMensual;
    }

    public void setCostoMantenimientoMensual(int costoMantenimientoMensual) throws DatoInvalidoException {
        if (costoMantenimientoMensual <= 0) {
            throw new DatoInvalidoException("El costo de mantenimiento mensual debe ser mayor a 0.");
        }
        this.costoMantenimientoMensual = costoMantenimientoMensual;
    }

    public int getAñoInstalacion() {
        return añoInstalacion;
    }

    public void setAñoInstalacion(int añoInstalacion) throws DatoInvalidoException {
        if (añoInstalacion <= 0) {
            throw new DatoInvalidoException("El año de instalacion debe ser mayor a 0.");
        }
        this.añoInstalacion = añoInstalacion;
    }
   
    public Fabricante getFabricante() {
        return fabricante;
    }

    public void setFabricante(Fabricante fabricante) throws DatoInvalidoException {
        if (fabricante == null) {
            throw new DatoInvalidoException("Debe asignar un fabricante.");
        }
        this.fabricante = fabricante;
    }

    
    public abstract String getTipo();

    protected abstract String getDetalleEspecifico();

    
    public String getDetalle() {
        String sep = System.lineSeparator();
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(this.idAtraccion).append(sep);
        sb.append("Nombre: ").append(this.nombre).append(sep);
        sb.append("Tipo: ").append(getTipo()).append(sep);
        sb.append("Capacidad Maxima: ").append(this.capacidadMaxima).append(sep);        
        sb.append("Costo mantenimiento mensual $ : ").append(this.costoMantenimientoMensual).append(sep);
        sb.append("Año de instalacion: ").append(this.añoInstalacion).append(sep);
        sb.append("Fabricante: ").append(this.fabricante).append(sep);
        sb.append(getDetalleEspecifico());
        return sb.toString();
    }

    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Atraccion)) {
            return false;
        }
        Atraccion other = (Atraccion) obj;
        return this.idAtraccion == other.idAtraccion;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idAtraccion);
    }

    
    @Override
    public String toString() {
        return "[" + idAtraccion + "] " + nombre + " - " + getTipo();
    }
}
    

