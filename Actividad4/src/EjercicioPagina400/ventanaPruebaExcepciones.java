/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EjercicioPagina400;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 *
 * @author Garces
 */
public class ventanaPruebaExcepciones extends JFrame{
    
    private JTextArea txtAreaConsola;
    
    public ventanaPruebaExcepciones(){
        setTitle("Prueba de Excepciones con Interfaz Gráfica");
        setSize(480, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        JLabel lblInstruccion = new JLabel("Ejecucion de la secuencia de excepciones");
        lblInstruccion.setBounds(30,20,400,25);
        add(lblInstruccion);
        
        JButton btnEjecutarTodo = new JButton("Ejecutar secuencia");
        btnEjecutarTodo.setBounds(140,60,180,35);
        add(btnEjecutarTodo);
        
        txtAreaConsola = new JTextArea();
        txtAreaConsola.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtAreaConsola);
        scrollPane.setBounds(30, 115, 410, 240);
        add(scrollPane);
        
        btnEjecutarTodo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtAreaConsola.setText("");
                
                try{
                    txtAreaConsola.append("Ingresando al primer try\n");
                    double cociente = 10000/0;
                    txtAreaConsola.append("Despues de la division\n");
                }
                catch(ArithmeticException ex){
                    txtAreaConsola.append("División por cero\n");
                }
                finally{
                    txtAreaConsola.append("Ingresando al primer finally\n");
                }
                
                try{
                    txtAreaConsola.append("Ingresando al segundo try\n");
                    Object objeto = null;
                    objeto.toString();
                    txtAreaConsola.append("Imprimiento objeto\n");
                }
                catch(ArithmeticException ex){
                    txtAreaConsola.append("Division por cero\n");
                }
                catch(Exception ex){
                    txtAreaConsola.append("Ocurrio una excepción\n");
                }
                finally{
                    txtAreaConsola.append("Ingresando al segundo finally\n");
                }
            }
        });
    }
    
    public static void main(String[] args){
        SwingUtilities.invokeLater(()->{
            new ventanaPruebaExcepciones().setVisible(true);
        });
    }
    
}
