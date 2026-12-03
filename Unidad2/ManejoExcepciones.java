/*MANEJO DE EXCEPCIONES*/

public class ManejoExcepciones{

    public void procesar(int divisor) throws Exception{     //      'throws' avisa en la firma que el método delega una Checked Exception
        
        if(divisor == 0){
            
            throw new ArithmeticException("No se puede dividir por cero");      //      'throw' dispara manualmente la excepción
            
        }
        
        System.out.println(100 / divisor);
        
    }

    public void ejecutar(){
        
        try{
            
            procesar(0);
        
        } 
        catch(ArithmeticException e){
            
            System.out.println("Error matematico: " + e.getMessage());      //      SIEMPRE capturar primero las subclases (más específicas)
        
        } 
        catch(Exception e){
            
            System.out.println("Error general: " + e.getMessage());     //      y al final las superclases (más generales)
            
        } 
        finally{
            
            System.out.println("Bloque finally ejecutado.");        //      se ejecuta SIEMPRE (haya o no excepción), ideal para cerrar recursos
            
        }
        
    }
    
}