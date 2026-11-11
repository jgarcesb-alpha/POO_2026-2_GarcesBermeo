/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalculosNumericos;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 *
 * @author Garces
 */
public class ventanaCalculos extends JFrame{
    private JTextField txtValor;
    private JLabel lblResultado;
    
    public ventanaCalculos(){
        setTitle("Calculo de Logaritmo Neperiano y de Raiz Cuadrada");
        setSize(380, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        JLabel lblInstruccion = new JLabel("Ingrese un valor (x>0):");
        lblInstruccion.setBounds(30,30,180,25);
        add(lblInstruccion);
        
        txtValor = new JTextField();
        txtValor.setBounds(210,30,120,25);
        add(txtValor);
        
        JButton btnCalcularLN = new JButton("Calcular Ln(x)");
        btnCalcularLN.setBounds(30,80,155,35);
        add(btnCalcularLN);
        
        JButton btnCalcularRaiz = new JButton("Calcular Raiz");
        btnCalcularRaiz.setBounds(205,80,155,35);
        add(btnCalcularRaiz);
        
        lblResultado = new JLabel("Resultado: ");
        lblResultado.setBounds(30, 150, 300, 25);
        add(lblResultado);
        
        btnCalcularRaiz.addActionListener((ActionEvent e) -> {
            ejecutarOperacion("raiz");
        });
        
        btnCalcularLN.addActionListener((ActionEvent e) -> {
            ejecutarOperacion("ln");
        });
    }
        private void ejecutarOperacion(String tipo){
            try{
                String texto = txtValor.getText().trim();
                if(texto.isEmpty()){
                    throw new IllegalArgumentException("El campo no puede estar vacio");
                }
                double valor=Double.parseDouble(texto);
                
                if (tipo.equals("ln")){
                    double resultado = CalculosNumericos.CalcularLN(valor);
                    lblResultado.setText(String.format("Ln(%.2f)=%.4f", valor, resultado));
                }
                else if (tipo.equals("raiz")){
                    double resultado = CalculosNumericos.CalcularRaiz(valor);
                    lblResultado.setText(String.format("Raiz(%.2f)=%.4f", valor, resultado));
                }
            }
            catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Por favor ingrese un numero valido", "Error de formato", JOptionPane.ERROR_MESSAGE);
            }
            catch(IllegalArgumentException ex){
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error de validación", JOptionPane.WARNING_MESSAGE);
            }
        }
    
    
    public static void main(String[] args){
        SwingUtilities.invokeLater(()->{
            new ventanaCalculos().setVisible(true);
        });
    }
}
