class Animal{
    
    void sonido(){ 
        
        System.out.println("Sonido genérico"); 
        
    }
    static void info(){ 
        
        System.out.println("Info Animal"); 
        
    }

}

class Perro extends Animal{
    
    @Override
    void sonido(){ 
        
        System.out.println("Guau"); 
        
    }
    static void info(){ 
        
        System.out.println("Info Perro"); 
        
    }
    
}

//      en el main:
Animal a = new Perro();     //      upcasting (Polimorfismo)

a.sonido();     //      imprime: "Guau" -> Ligadura DINÁMICA
a.info();       //      imprime: "Info Animal" -> Ligadura ESTÁTICA

/*
- Polimorfismo (Animal a = new Perro()): La variable de referencia es de tipo Animal (izquierda)
    pero en memoria apunta a un objeto real Perro (derecha)
- Ligadura Dinámica (a.sonido()): Como es un método de instancia sobrescrito (@Override) 
    Java espera hasta el tiempo de ejecución para ver qué objeto hay realmente en memoria (Perro) 
    y ejecuta su versión
- Ligadura Estática (a.info()): Como es static (pertenece a la clase, no al objeto 
    también aplica a private, final y sobrecargados), el compilador lo resuelve en tiempo de compilación 
    mirando solo el tipo de la referencia (Animal), ignorando que adentro hay un Perro
*/