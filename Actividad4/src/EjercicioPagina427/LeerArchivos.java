/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPagina427;
import java.io.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

/**
 *
 * @author Garces
 */
public class LeerArchivos {
    
    String rutaArchivo = "prueba.txt";
    public void leerArchivoTexto(JTextArea txtAreaConsola){
        try(BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))){
            String linea;
            txtAreaConsola.setText("");
            txtAreaConsola.append("leyendo archivo: " + rutaArchivo + "\n");
            txtAreaConsola.append("------------\n");
            
            while ((linea = br.readLine()) != null ){
                txtAreaConsola.append(linea + "\n");
            }
            
            txtAreaConsola.append("=========\n");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error al leer el archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}