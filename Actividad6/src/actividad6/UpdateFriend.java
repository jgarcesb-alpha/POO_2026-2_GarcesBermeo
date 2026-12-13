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
public class UpdateFriend {
    public boolean actualizarNumero(String nombreBuscado, long nuevoNumero) throws IOException{
        File original = new File(AddFriend.RUTA_ARCHIVO);
        File temporal = new File(AddFriend.RUTA_TEMP);
        if (!original.exists()){
            return false;
        }
        boolean actualizado = false;
        
        RandomAccessFile rafOrig = new RandomAccessFile(original, "r");
        RandomAccessFile rafTemp = new RandomAccessFile(temporal, "rw");
        
        try(rafOrig; rafTemp){
            rafTemp.setLength(0);
            String linea;
            while ((linea = rafOrig.readLine()) != null){
                if (linea.trim().isEmpty()){
                    continue;
                }
                String[] partes = linea.split(AddFriend.SEP);
                if (partes.length >= 2  && partes[0].equalsIgnoreCase(nombreBuscado)){
                    linea = partes[0] + AddFriend.SEP + nuevoNumero;
                    actualizado = true;
                }
                rafTemp.writeBytes(linea + System.lineSeparator());
            }
        }
        if (actualizado){
            copiarTemporalAOriginal(temporal, original);
        } else{
            temporal.delete();
        }
        return actualizado;
    }
    
    private void copiarTemporalAOriginal(File temporal, File original) throws IOException{
        RandomAccessFile rafOrig = new RandomAccessFile(original, "rw");
        RandomAccessFile rafTemp = new RandomAccessFile(temporal, "r");
        
        try(rafTemp; rafOrig ){
            rafOrig.setLength(0);
            String linea;
            while((linea = rafTemp.readLine()) != null){
                rafOrig.writeBytes(linea + System.lineSeparator());
            }
        }
        temporal.delete();
    }
}
