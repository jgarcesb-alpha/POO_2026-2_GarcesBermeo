/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClaseVendedor;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author Garces
 */
public class ventanaVendedor extends JFrame{
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtEdad;
    private JLabel lblResultado;
    
    public ventanaVendedor(){
            setTitle("Registro de Vendedor");
            setSize(400, 300);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setLayout(null);
            
            JLabel lblNombre = new JLabel("Nombre:");
            lblNombre.setBounds(30,30, 100, 25);
            add(lblNombre);
            
            txtNombre = new JTextField();
            txtNombre.setBounds(140,30,200,25);
            add(txtNombre);
            
            JLabel lblApellido = new JLabel("Apellido:");
            lblApellido.setBounds(30,70, 100, 25);
            add(lblApellido);
            
            txtApellido = new JTextField();
            txtApellido.setBounds(140, 70, 200, 25);
            add(txtApellido);
            
            JLabel lblEdad = new JLabel("Edad:");
            lblEdad.setBounds(30,110, 100, 25);
            add(lblEdad);
            
            txtEdad = new JTextField();
            txtEdad.setBounds(140,110,200,25);
            add(txtEdad);
            
            JButton btnRegistrar = new JButton("Registrar");
            btnRegistrar.setBounds(140,160,120,30);
            add(btnRegistrar);
            
            btnRegistrar.addActionListener(new ActionListener(){
                
                public void actionPerformed(ActionEvent e){
                    try{
                        String nombre = txtNombre.getText().trim();
                        String apellido = txtApellido.getText().trim();
                        
                        if (nombre.isEmpty() || apellido.isEmpty()){
                            throw new IllegalArgumentException("El nombre y el apellido son obligatorios.");
                        }
                      
                        int edad = Integer.parseInt(txtEdad.getText().trim());
                        
                        Vendedor v = new Vendedor(nombre, apellido);
                        v.verificarEdad(edad);
                        
                        JOptionPane.showMessageDialog(null, "Vendedor registrado con éxito \nNombre: " + v.nombre + " " + v.apellido + "\n Edad: " + v.edad, "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
                    }
                    catch (NumberFormatException ex){
                        JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido para la edad.", "Error de formato", JOptionPane.ERROR_MESSAGE);
                    }
                    catch (IllegalArgumentException ex){
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Error de Validación", JOptionPane.WARNING_MESSAGE);
                    }
                }
                
            });   
    }
            
public static void main(String[] args){
    SwingUtilities.invokeLater(()->{
        new ventanaVendedor().setVisible(true);
    });
}            
    }