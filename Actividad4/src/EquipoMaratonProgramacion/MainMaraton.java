/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EquipoMaratonProgramacion;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Garces
 */
public class MainMaraton extends JFrame{
    private JTextField txtNombreEquipo, txtUniversidad, txtLenguaje, txtIntegrantes, txtNombreProg, txtApellidoProg;
    private JButton btnCrearEquipo, btnAgregarProgramador;
    private JTextArea txtAreaConsola;
    
    private EquipoMaratonProgramacion equipo;
    
    public MainMaraton(){
        setTitle("Registro de Maraton de Programacion");
        setSize(500, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        JLabel lblEq = new JLabel("Datos del Equipo");
        lblEq.setBounds(30,15,200,25);
        add(lblEq);
        
        JLabel lbl1 = new JLabel("Nombre Equipo:");
        lbl1.setBounds(30,45,130,25);
        add(lbl1);
        
        txtNombreEquipo = new JTextField();
        txtNombreEquipo.setBounds(160,45,280,25);
        add(txtNombreEquipo);
        
        JLabel lbl2 = new JLabel("Universidad: ");
        lbl2.setBounds(30, 75, 130, 25);
        add(lbl2);
        txtUniversidad = new JTextField();
        txtUniversidad.setBounds(160, 75, 280, 25);
        add(txtUniversidad);
        
        JLabel lbl3 = new JLabel("Lenguaje: ");
        lbl3.setBounds(30, 105, 130, 25);
        add(lbl3);
        txtLenguaje = new JTextField();
        txtLenguaje.setBounds(160, 105, 280, 25);
        add(txtLenguaje);
        
        JLabel lbl4 = new JLabel("No. de Integrantes");
        lbl4.setBounds(30, 135, 130, 25);
        add(lbl4);
        txtIntegrantes = new JTextField();
        txtIntegrantes.setBounds(160, 135, 80, 25);
        add(txtIntegrantes);
        
        btnCrearEquipo = new JButton("Crear Equipo");
        btnCrearEquipo.setBounds(250, 135, 190, 25);
        add(btnCrearEquipo);
        
        JLabel lblProg = new JLabel("Registrar Integrantes");
        lblProg.setBounds(30, 175, 200, 25);
        add(lblProg);
        
        JLabel lbl5 = new JLabel("Nombre Programador:");
        lbl5.setBounds(30, 205, 140, 25);
        add(lbl5);
        txtNombreProg = new JTextField();
        txtNombreProg.setBounds(170, 205, 270, 25);
        txtNombreProg.setEnabled(false); // Desactivado hasta crear el equipo
        add(txtNombreProg);

        JLabel lbl6 = new JLabel("Apellido Programador:");
        lbl6.setBounds(30, 235, 140, 25);
        add(lbl6);
        txtApellidoProg = new JTextField();
        txtApellidoProg.setBounds(170, 235, 270, 25);
        txtApellidoProg.setEnabled(false);
        add(txtApellidoProg);
        
        btnAgregarProgramador = new JButton("Añadir Programador");
        btnAgregarProgramador.setBounds(170, 270, 270, 30);
        btnAgregarProgramador.setEnabled(false);
        add(btnAgregarProgramador);
        
        txtAreaConsola = new JTextArea();
        txtAreaConsola.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtAreaConsola);
        scroll.setBounds(30, 315, 410, 145);
        add(scroll);
        
        btnCrearEquipo.addActionListener((ActionEvent e) -> {
            try{
                String nombreEq = txtNombreEquipo.getText().trim();
                String univ = txtUniversidad.getText().trim();
                String lang = txtLenguaje.getText().trim();
                
                if (nombreEq.isEmpty() || univ.isEmpty() || lang.isEmpty()){
                    throw new IllegalArgumentException("Todos los campos del equipo son obligatorios.");
                }
                
                int tam = Integer.parseInt(txtIntegrantes.getText().trim());
                
                equipo = new EquipoMaratonProgramacion(nombreEq, univ, lang, tam);
                
                txtAreaConsola.append("¡Equipo '" + nombreEq + "' creado con exito!\n");
                txtAreaConsola.append("Capacidad: " + tam + " integrantes. Ingrese los programadores.\n\n");
                
                txtNombreEquipo.setEnabled(false);
                txtUniversidad.setEnabled(false);
                txtLenguaje.setEnabled(false);
                txtIntegrantes.setEnabled(false);
                btnCrearEquipo.setEnabled(false);
                
                txtNombreProg.setEnabled(true);
                txtApellidoProg.setEnabled(true);
                btnAgregarProgramador.setEnabled(true);
                
            }
            catch(NumberFormatException ex)
            {
                JOptionPane.showMessageDialog(null, "El tamaño del equipo debe ser un número entero (2 o 3)", "Error de formato", JOptionPane.ERROR_MESSAGE);
            }
            catch(IllegalArgumentException ex)
            {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error de Validación", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        btnAgregarProgramador.addActionListener((ActionEvent e) -> {
            try{
                String nomP = txtNombreProg.getText().trim();
                String apP = txtApellidoProg.getText().trim();
                
                Programador prog = new Programador(nomP, apP);
                
                equipo.addProgramador(prog);
                
                txtAreaConsola.append("->Programador agregado: " + prog.getStrNombre() + " " + prog.getStrApellido() + "(" + equipo.getCantidadActual() + "/" + equipo.getTamanoMaximo() + ")\n");
                
                txtNombreProg.setText("");
                txtApellidoProg.setText("");
                
                if (equipo.equipoCompleto()){
                    txtAreaConsola.append("\n¡EQUIPO COMPLETO, LISTO PARA LA MARATON!\n");
                    txtNombreProg.setEnabled(false);
                    txtApellidoProg.setEnabled(false);
                    btnAgregarProgramador.setEnabled(false);
                    JOptionPane.showMessageDialog(null, "Equipo completo y registrado", "Registro completo", JOptionPane.INFORMATION_MESSAGE);
                }
            }
            catch(IllegalArgumentException | IllegalStateException ex){
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error de Validacion", JOptionPane.WARNING_MESSAGE);
            }
        });
    }
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            new MainMaraton().setVisible(true);
        });
    }
    
}
