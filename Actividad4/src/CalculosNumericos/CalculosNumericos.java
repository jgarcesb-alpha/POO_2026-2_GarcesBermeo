/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalculosNumericos;
import java.util.*;

/**
 *
 * @author Garces
 */
public class CalculosNumericos {    
    /**
     *
     * @param valor
     * @return 
     */
    public static double CalcularLN(double valor){
        
         if (valor <= 0){
            throw new IllegalArgumentException("El valor debe ser mayor a 0");
        }
        return Math.log(valor);
    }
    
    public static double CalcularRaiz(double valor){
        
        if (valor < 0){
            throw new IllegalArgumentException("El valor debe ser mayor o igual a 0");
        }
    return Math.sqrt(valor);
    }
}
