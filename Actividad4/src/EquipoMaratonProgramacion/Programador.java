/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EquipoMaratonProgramacion;

/**
 *
 * @author Garces
 */
class Programador {
    
    private String strNombre;
    private String strApellido;

    public Programador(String strNombre, String strApellido) {
        validarTexto(strNombre, "Nombre");
        validarTexto(strApellido, "Apellidos");
        
        this.strNombre = strNombre;
        this.strApellido = strApellido;
    }
    
    private void validarTexto(String texto, String campo){
        if (texto == null || texto.trim().isEmpty()){
            throw new IllegalArgumentException("El campo "+campo+" no puede estar vacío.");    
        }
        else if(texto.length() >= 20){
            throw new IllegalArgumentException("El campo "+campo+" no puede tener mas de 19 caracteres.");
        }
        else if(!texto.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")){
            throw new IllegalArgumentException("El campo "+campo+" solo debe contener letras");
        }
    }

    public String getStrNombre() {
        return strNombre;
    }

    public String getStrApellido() {
        return strApellido;
    }
    
}
