/*LIGADURA TARDIA*/

import java.util.ArrayList;
import java.util.List;

class Animal{       //      CLASE MADRE
    public void hacerSonido(){
        
        System.out.println("Sonido genérico");
        
    }
    
}

class Perro extends Animal{     //     CLASE HIJA         
    
    @Override
    public void hacerSonido(){
    
        System.out.println("Guau!");
    }
    
}

class Gato extends Animal{      //     CLASE HIJA
    
    @Override
    public void hacerSonido(){
        
        System.out.println("Miau!");
        
    }
    
}

public class Main{
    
    public static void main(String[] args) {
    
        Animal miMascota;       // Upcasting: referencia tipo Animal, objeto real Perro/Gato

        miMascota = new Perro();
        miMascota.hacerSonido(); // Imprime: "Guau!"

        miMascota = new Gato();
        miMascota.hacerSonido(); // Imprime: "Miau!"
        
    }
    
}

/*Con Array*/
public class Main{
    
    public static void main(String[] args){
        
        Animal[] animales = { new Perro(), new Gato(), new Perro() };       // Array polimórfico: el tipo estático de cada celda es 'Animal'

        for(Animal a : animales){
            
            a.hacerSonido();        //      Ligadura tardía en cada iteración
        
        }
        
        // Salida:
        // Guau!
        // Miau!
        // Guau!
        
    }
    
}

/*Con ArrayList*/

public class Main{
    public static void main(String[] args){
        
        // Colección polimórfica
        List<Animal> zoologico = new ArrayList<>();
        zoologico.add(new Perro());
        zoologico.add(new Gato());

        for(Animal a : zoologico){
            
            a.hacerSonido(); // Resuelto en tiempo de ejecución
            
        }
        
    }
    
}