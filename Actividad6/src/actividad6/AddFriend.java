/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad6;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
/**
 *
 * @author Garces
 */
public class AddFriend {
    public static final String RUTA_ARCHIVO = "friendsContact.txt";
    public static final String RUTA_TEMP = "friendsContact_temp.txt";
    public static final String SEP = "!";
    
    public boolean agregar(String nombre, long numero) throws IOException{
        File archivo = new File(RUTA_ARCHIVO);
        if (!archivo.exists()){
            archivo.createNewFile();
        }
        try(RandomAccessFile raf = new RandomAccessFile(archivo, "rw")){
            String linea;
            while ((linea = raf.readLine())!= null){
                if (linea.trim().isEmpty()){
                    continue;
                }
                String[] partes = linea.split(SEP);
                if (partes.length >= 2){
                    String nombreExistente = partes[0];
                    long numeroExistente = Long.parseLong(partes[1]);
                    if (nombreExistente.equalsIgnoreCase(nombre) || numeroExistente == numero){
                        return false;
                    }
                    
                }
            }
            raf.seek(raf.length());
            raf.writeBytes(nombre+SEP+numero+System.lineSeparator());
        }
        return true;
    }
    
}
