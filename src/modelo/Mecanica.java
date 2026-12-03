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
public class Mecanica extends Atraccion implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private int velocidadMaxima;
    
    public Mecanica (int idAtraccion, String nombre, int capacidadMaxima, int costoMantenimientoMensual, int añoInstalacion, Fabricante fabricante, int velocidadMaxima) throws DatoInvalidoException {
        super(idAtraccion, nombre, capacidadMaxima, costoMantenimientoMensual, añoInstalacion, fabricante);
        this.setVelocidadMaxima(velocidadMaxima);
    }

    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(int velocidadMaxima) throws DatoInvalidoException {
        if (velocidadMaxima <= 0) {
            throw new DatoInvalidoException("La velocidad debe ser mayor a 0.");
        }
        this.velocidadMaxima = velocidadMaxima;
    }
    
    @Override
    public String getTipo() {
        return "Mecanica";
    }

    @Override
    protected String getDetalleEspecifico() {
        return "Velocidad Maxima : " + this.velocidadMaxima + "km/h";
    }
    
    
        
    
}
