/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import interfaces.Persistencia;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GestorJSON<T> implements Persistencia<T> {

    private String path;
    private Class<T[]> tipoArray;

    public GestorJSON(String path, Class<T[]> tipoArray) {
        this.path = path;
        this.tipoArray = tipoArray;
    }

    @Override
    public void guardar(List<T> lista) {
        try (Writer writer = new FileWriter(this.path)) {

            Gson gson = new Gson();
            gson.toJson(lista, writer);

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

        try (Reader reader = new FileReader(archivo)) {

            Gson gson = new Gson();
            T[] array = gson.fromJson(reader, this.tipoArray);

            if (array == null) {
                return new ArrayList<>();
            }
            return new ArrayList<>(Arrays.asList(array));

        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        } catch (JsonSyntaxException e) {
            System.out.println("El archivo JSON está dañado: " + e.getMessage());
        }

        return new ArrayList<>();
    }
}
