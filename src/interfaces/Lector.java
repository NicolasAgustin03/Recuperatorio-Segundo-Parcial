/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

/**
 *
 * @author Nicolas
 */
import java.util.List;

// Solo lectura: alcanza para las agencias.
public interface Lector<T> {

    List<T> cargar();
}
