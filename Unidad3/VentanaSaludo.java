/*VENTANAS CPON SWING SENCILLO*/

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class VentanaSaludo extends JFrame{

    private JTextField campoNombre;
    private JButton btnSaludar;
    private JLabel lblResultado;

    public VentanaSaludo(){

        //      1. configuración de la ventana (contenedor de alto nivel)

        setTitle("Demo Swing");
        setSize(300 , 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());        //      administrador de diseño

        //      2. instanciacion y agregado de componentes
        campoNombre = new JTextField(12);
        btnSaludar = new JButton("Saludar");
        lblResultado = new JLabel("Esperando...");

        add(campoNombre);
        add(btnSaludar);
        add(lblResultado);

        //      3. registro del Listener (con clase anónima)
        btnSaludar.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){
            
                lblResultado.setText("Hola , " + campoNombre.getText());
            
            }

        });
    
        //      equivalente con Lambda (Java 8+):
        // btnSaludar.addActionListener(e -> lblResultado.setText("Hola , " + campoNombre.getText()));
    
    }

    public static void main(String[] args){

        SwingUtilities.invokeLater(() -> new VentanaSaludo().setVisible(true));     //      buena practica: iniciar la GUI en el Event Dispatch Thread (EDT)
    
    }

}