import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// 1. Contenedor principal con 'J' (JFrame)
public class VentanaSwing extends JFrame{

    private JTextField campo;
    private JButton boton;
    private JLabel etiqueta;

    public VentanaSwing(){

        super("Ejemplo Swing");

        // 2. Cierre directo sin necesidad de WindowAdapter (reemplaza al windowClosing de AWT)
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 3. Uso de JPanel como contenedor intermedio (por defecto usa FlowLayout)
        JPanel panel = new JPanel();
        campo = new JTextField(15);
        boton = new JButton("Saludar");
        etiqueta = new JLabel("Esperando...");

        panel.add(campo);
        panel.add(boton);
        panel.add(etiqueta);

        // JFrame usa BorderLayout por defecto; agregamos el panel al centro
        add(panel, BorderLayout.CENTER);

        // 4. Manejo de eventos (el paquete java.awt.event se comparte con AWT)
        boton.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e){

                String texto = campo.getText();

                if(texto.trim().isEmpty()){
                    // 5. Ventana emergente modal rápida propia de Swing (reemplaza al Dialog manual)
                    JOptionPane.showMessageDialog(VentanaSwing.this, "Ingresá un nombre");
                
                } 
                else{

                    etiqueta.setText("Hola " + texto);

                }

            }

        });

        pack();
        setLocationRelativeTo(null); // Centra la ventana en la pantalla

    }

    public static void main(String[] args){

        // Swing no es thread-safe: se inicia en el Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> new VentanaSwing().setVisible(true));

    }
    
}