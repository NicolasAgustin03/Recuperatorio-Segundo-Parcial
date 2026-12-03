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

// Lectura y escritura: la usa el gestor de misiones.
public interface Persistencia<T> extends Lector<T> {

    void guardar(List<T> lista);
}
