/*SOBRECARGAS DE CONSTRUCTORES Y METODOS*/

public class Calculadora{
    
    private String modelo;

    // 1. Sobrecarga de Constructores
    public Calculadora(){
        
        this("Basica");     //      ñlama al otro constructor (reutiliza logica)
    
    }
    public Calculadora(String modelo){
        
        this.modelo = modelo;
    
        
    }

    // 2. Sobrecarga de Metodos
    public int sumar(int a , int b){
        
        return a + b;
        
    }
    public double sumar(double a, double b){        //       cambia el tipo
    
        return a + b;
        
    }
    public int sumar(int a, int b, int c){      //      cambia la cantidad
    
        return a + b + c;
        
    }
    
}