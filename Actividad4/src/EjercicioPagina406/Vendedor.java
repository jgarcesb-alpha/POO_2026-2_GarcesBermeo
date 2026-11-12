/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPagina406;

public class Vendedor {
    String nombre;
    String apellido;
    int edad;

    public Vendedor(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }
    
    void verificarEdad(int edad) {
         if (edad >= 120 || edad<0){
            throw new IllegalArgumentException("La edad no puede ser negativa ni mayor a 120 años");
        }
        if (edad<18){
            throw new IllegalArgumentException("El vendedor debe ser mayor de 18 años");
        }
        else this.edad=edad;
    }
}
