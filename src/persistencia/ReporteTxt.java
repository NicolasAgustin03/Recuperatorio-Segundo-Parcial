/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import modelo.Atraccion;


public class ReporteTxt {

    public static final String PATH = "atracciones_alta_capacidad.txt";

    
    public void exportar(List<Atraccion> atracciones, String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {

            bw.write("ATRACCIONES DE ALTA CAPACIDAD (mayores a 50 PERSONAS)");
            bw.newLine();
            bw.write("Cantidad: " + atracciones.size());
            bw.newLine();
            bw.newLine();

            for (Atraccion a : atracciones) {
                bw.write(a.getDetalle());
                bw.newLine();
                bw.newLine();   
            }
        }
    }

    
    public List<String> leer(String path) throws IOException {
        List<String> lineas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }
        }
        return lineas;
    }
}
