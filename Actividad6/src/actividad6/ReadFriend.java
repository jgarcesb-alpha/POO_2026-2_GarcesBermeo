/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad6;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Garces
 */
public class ReadFriend {
    public List<String[]> leerTodos() throws IOException{
        List<String[]> contactos = new ArrayList<>();
        File archivo = new File(AddFriend.RUTA_ARCHIVO);
        if(!archivo.exists()){
            return contactos;
        }
        try(RandomAccessFile raf = new RandomAccessFile(archivo, "r")){
            String linea;
            while((linea=raf.readLine())!=null){
                if (linea.trim().isEmpty()){
                    continue;
                }
                String[] partes = linea.split(AddFriend.SEP);
                if (partes.length >=2){
                    contactos.add(new String[]{partes[0], partes[1]});
                }
            }
        }
        return contactos;
    }
}
