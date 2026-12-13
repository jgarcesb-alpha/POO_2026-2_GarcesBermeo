/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad6;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;

/**
 *
 * @author Garces
 */
public class actividad6 extends JFrame{
    private final AddFriend addFriend = new AddFriend();
    private final ReadFriend reader = new ReadFriend();
    private final UpdateFriend updater = new UpdateFriend();
    private final DeleteFriend deleter = new DeleteFriend();
    
    private final JTextField txtNombre = new JTextField(14);
    private final JTextField txtNumero = new JTextField(16);
    private final DefaultTableModel modeloTabla = new DefaultTableModel(
    new Object[]{"Nombre", "Numero"}, 0
    ){
        @Override
        public boolean isCellEditable(int row, int column){
            return false;
        }
    };
    private final JTable tabla = new JTable(modeloTabla);
    
    public actividad6(){
        super("Agenda CRUD - Actividad 6");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(540, 360);
        setLocationRelativeTo(null);
        construirUI();
        refrescarTabla();
    }
    
    private void construirUI(){
        setLayout(new BorderLayout(10,10));
        
        JPanel panelForm = new JPanel(new GridLayout(2,3,8,6));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        panelForm.add(new JLabel("Nombre:"));
        panelForm.add(new JLabel("Numero:"));
        panelForm.add(new JLabel(""));
        
        panelForm.add(txtNombre);
        panelForm.add(txtNumero);
        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(e -> limpiarCampos());
        panelForm.add(btnLimpiar);
        add(panelForm, BorderLayout.NORTH);
        
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        add(scroll, BorderLayout.CENTER);
        
        tabla.getSelectionModel().addListSelectionListener(e ->{
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() != -1){
                int fila = tabla.getSelectedRow();
                txtNombre.setText(modeloTabla.getValueAt(fila, 0).toString());
                txtNumero.setText(modeloTabla.getValueAt(fila, 1).toString());
            }
        });
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        JButton btnCrear = new JButton("Agregar");
        JButton btnLeer = new JButton("Refrescar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        
        btnCrear.addActionListener(e -> accionCrear());
        btnLeer.addActionListener(e -> refrescarTabla());
        btnActualizar.addActionListener(e -> accionActualizar());
        btnEliminar.addActionListener(e -> accionEliminar());
        
        panelBotones.add(btnCrear);
        panelBotones.add(btnLeer);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    private void accionCrear(){
        String nombre = txtNombre.getText().trim();
        String textoNumero = txtNumero.getText().trim();
        
        if (nombre.isEmpty() || textoNumero.isEmpty()){
            mostrarAviso("Completa Nombre y Número");
            return;
        }
        if (nombre.contains(AddFriend.SEP) || textoNumero.contains(AddFriend.SEP)){
            mostrarAviso("No uses '"+AddFriend.SEP+"' en los campos.");
            return;
        }
        try{
            long numero = Long.parseLong(textoNumero);
            if (addFriend.agregar(nombre, numero)){
                refrescarTabla();
                limpiarCampos();
                mostrarAviso("Contacto guardado");
            } else{
                mostrarAviso("Ya existe un contacto con ese nombre o numero");
            }
        } catch (NumberFormatException ex){
            mostrarAviso("El numero debe contener solo digitos");
        } catch (IOException ex){
            mostrarError("Error al guardar: " + ex.getMessage());
        }
    }
    private void refrescarTabla(){
        modeloTabla.setRowCount(0);
        try{
            for (String[] fila : reader.leerTodos()){
                modeloTabla.addRow(fila);
            }
        } catch (IOException ex){
            mostrarError("Error al leer: " + ex.getMessage());
        }
    }
    private void accionActualizar(){
        String nombre = txtNombre.getText().trim();
        String textoNumero = txtNumero.getText().trim();
        
        if (nombre.isEmpty() || textoNumero.isEmpty()){
            mostrarAviso("Indica nombre y nuevo numero");
            return;
        }
        if (nombre.contains(AddFriend.SEP) || textoNumero.contains(AddFriend.SEP)){
            mostrarAviso("No uses '"+AddFriend.SEP+"' en los campos.");
            return;
        }
        
        try {
            long nuevoNumero = Long.parseLong(textoNumero);
            if (updater.actualizarNumero(nombre, nuevoNumero)){
                refrescarTabla();
                limpiarCampos();
                mostrarAviso("Numero actualizado.");
            } else {
                mostrarAviso("No se encontro el contacto: " + nombre);
            }
        } catch (NumberFormatException ex){
            mostrarAviso("El numero debe contener solo digitos.");
        } catch (IOException ex) {
            mostrarError("Error al actualizar: " + ex.getMessage());
        }
    }
    private void accionEliminar(){
        String nombre = txtNombre.getText().trim();
        
        if (nombre.isEmpty()){
            mostrarAviso("Ingresa o selecciona el nombre a eliminar");
            return;
        }
        
        try{
            if(deleter.eliminarPorNombre(nombre)){
                refrescarTabla();
                limpiarCampos();
                mostrarAviso("Contacto eliminado.");
            } else {
                mostrarAviso("No se encontro el contacto: " + nombre);
            }
        } catch (IOException ex) {
            mostrarError("Error al eliminar: " + ex.getMessage());
        }
    }
    private void limpiarCampos(){
        txtNombre.setText("");
        txtNumero.setText("");
        tabla.clearSelection();
    }
    private void mostrarAviso(String msg){
        JOptionPane.showMessageDialog(this, msg, "Informacion", JOptionPane.INFORMATION_MESSAGE);
    }
    private void mostrarError(String msg){
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);        
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new actividad6().setVisible(true));
    }
}
