public class Vehiculo{      //      1. SUPERCLASE (Clase Madre)
    
    private String marca;     // 'protected': accesible directamente desde las subclases, oculto al exterior

    public Vehiculo(String marca){
        
        this.marca = marca;
    
    }
    
    public String getMarca(){
    
        return this.marca;
    
    }

    public void arrancar(){

        System.out.println("Encendiendo motor generico...");
        
    }

}

public class Auto extends Vehiculo{     //      2. SUBCLASE (Clase Hija): relacion "Es un" mediante 'extends'
    
    private int puertas;

    public Auto(String marca, int puertas){
        
        super(marca);       //      llama al constructor de la madre (1ra línea obligatoria)
        this.puertas = puertas;
    
    }

    
    @Override       //      3. SOBRESCRITURA (@Override): redefine el comportamiento heredado
    public void arrancar(){
    
        super.arrancar();       //      opcional: reutiliza la logica original de la madre
        System.out.println("Auto " + this.marca + " de " + this.puertas + " puertas listo");
    
    }
    
}