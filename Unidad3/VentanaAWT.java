import java.awt.*;
import java.awt.event.*;

public class VentanaAWT extends Frame{

    private TextField campo;
    private Button boton;
    private Label etiqueta;

    public VentanaAWT(){

        super("Ejemplo AWT");
        setLayout(new FlowLayout());

        campo = new TextField(15);
        boton = new Button("Saludar");
        etiqueta = new Label("Esperando...");

        add(campo);
        add(boton);
        add(etiqueta);

        //      evento de accion (con Lambda o Clase Anónima)
        boton.addActionListener(e -> etiqueta.setText("Hola " + campo.getText()));

        //      cierre de ventana usando WindowAdapter (evita implementar los 7 metodos de WindowListener)
        addWindowListener(new WindowAdapter(){
        
            @Override
            public void windowClosing(WindowEvent e){
        
                dispose();
                System.exit(0);
        
            }
        
        });

        pack();     //      ajusta el tamaño de la ventana a sus componentes
    
    }

    public static void main(String[] args){

        new VentanaAWT().setVisible(true);

    }

}