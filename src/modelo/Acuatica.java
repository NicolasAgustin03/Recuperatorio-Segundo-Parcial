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
public class Acuatica extends Atraccion implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private int profundidadMaxima;
    
    public Acuatica(int idAtraccion, String nombre, int capacidadMaxima, int costoMantenimientoMensual, int añoInstalacion, Fabricante fabricante, int profundidadMaxima) throws DatoInvalidoException {
        super(idAtraccion, nombre, capacidadMaxima, costoMantenimientoMensual, añoInstalacion, fabricante);
        this.setProfundidadMaxima(profundidadMaxima);
    }

    public int getProfundidadMaxima() {
        return profundidadMaxima;
    }

    public void setProfundidadMaxima(int profundidadMaxima) throws DatoInvalidoException {
        if (profundidadMaxima <= 0) {
            throw new DatoInvalidoException("La profundidad debe ser mayor a 0.");
        }
        this.profundidadMaxima = profundidadMaxima;
    }
    
    @Override
    public String getTipo() {
        return "Acuatica";
    }

    @Override
    protected String getDetalleEspecifico() {
        return "Profundidad Maxima : " + this.profundidadMaxima + "Metros";
    }
    
}
