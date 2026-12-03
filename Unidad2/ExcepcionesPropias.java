public class EdadInvalidaException extends Exception{       //      1. DEFINICION DE LA EXCEPCION PROPIA
/* 
- Hereda de 'Exception' -> Es CHECKED (el compilador obliga a manejarla o propagarla)
- (Si heredara de 'RuntimeException' , seria UNCHECKED)
*/

    public EdadInvalidaException(String mensaje){

        super(mensaje);     //      pasa el mensaje al constructor de Exception para poder usar getMessage()
    
    }

}


public class Persona{       //      2. CLASE DE NEGOCIO QUE LA LANZA Y PROPAGA

    private int edad;

    // 'throws' avisa en la firma que este método puede lanzar la excepción
    public void setEdad(int edad) throws EdadInvalidaException{

        if(edad < 0 || edad > 120){

            throw new EdadInvalidaException("La edad " + edad + " esta fuera de rango");        //      'throw' instancia y dispara manualmente la excepcion
        
        }
        
        this.edad = edad;
    
    }
}

// 3. CAPTURA EN EL MAIN
public class Main {
    public static void main(String[] args) {
        Persona p = new Persona();

        try {
            p.setEdad(-5); // Lanza la excepción y salta directo al catch
        } catch (EdadInvalidaException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
    }
}