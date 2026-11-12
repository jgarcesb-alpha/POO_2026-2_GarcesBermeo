/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPagina427;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
 *
 * @author Garces
 */
public class VentanaArchivos extends JFrame{
    private JTextArea txtAreaConsola;
    private JButton btnLeer;
    
    public VentanaArchivos(){
        setTitle("Lector de Archivos de Texto");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        btnLeer = new JButton("Leer Archivo");
        btnLeer.setBounds(135,25,160,35);
        add(btnLeer);
        
        txtAreaConsola = new JTextArea();
        txtAreaConsola.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtAreaConsola);
        scrollPane.setBounds(30,80,375,250);
        add(scrollPane);
        
        btnLeer.addActionListener((ActionEvent e) -> {
            LeerArchivos lector = new LeerArchivos();
            lector.leerArchivoTexto(txtAreaConsola);
        });
    }
    
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            new VentanaArchivos().setVisible(true);
        }
        );
    }
}
