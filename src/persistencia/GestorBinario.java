/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import interfaces.Persistencia;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GestorBinario<T extends Serializable> implements Persistencia<T> {

    private String path;

    public GestorBinario(String path) {
        this.path = path;
    }

    @Override
    public void guardar(List<T> lista) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(this.path))) {

            out.writeObject(lista);

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    @Override
    public List<T> cargar() {
        File archivo = new File(this.path);

        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(archivo))) {

            return new ArrayList<>((List<T>) in.readObject());

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }

        return new ArrayList<>();
    }
}
