/*public*/ abstract class Animal{       //      1. CLASE MADRE

    public abstract void hacerSonido();

}

/*public*/ class Perro extends Animal{      //      2. CLASES HIJAS

    @Override
    public void hacerSonido(){
    
        System.out.println("Guau");     //      comportamiento especifico 1
    
    }
    
}

/*public*/ class Gato extends Animal{

    @Override
    public void hacerSonido(){

        System.out.println("Miau");     //      comportamiento especifico 2

    }

}

public class Polimorfismo{      //      3. USO POLIMORFICO

    public static void main(String[] args){
    
        Animal miAnimal;        //      variable polimorfica (Tipo Estatico: Animal) 

        // asignacion polimorfica 1 (Tipo Dinamico: Perro)
        miAnimal = new Perro(); 
        miAnimal.hacerSonido();     //      por enlace dinamico imprime "Guau"

        // asignacion polimorfica 2 (Tipo Dinamico: Gato)
        miAnimal = new Gato();
        miAnimal.hacerSonido();     //      por enlace dinamico imprime "Miau"
        
    }
    
}

/*
- Variable Polimorfica (Animal miAnimal): Es una referencia declarada con un tipo general (superclase o interfaz)
    lo que le permite apuntar hoy a un Perro, mañana a un Gato y pasado a un Pajaro
- Asignacion Polimorfica (= new Perro()): Es el acto de guardar un objeto de una clase hija 
    dentro de esa variable padre (relacion "es un": un Perro es un Animal)

- Tipo Estatico: Es el tipo con el que declaraste la variable a la izquierda
    El compilador lo mira y dice: "Como miMascota es de tipo Animal, solo te voy a dejar llamar 
    a los metodos que existan en la clase Animal" 
    Si Perro tiene un metodo exclusivo ladrar() que no esta en Animal, miMascota.ladrar() no compila (aunque adentro haya un perro)
- Tipo Dinamico: Es el tipo del objeto que realmente se creo con new en memoria
    Puede ir cambiando si mas adelante haces miMascota = new Gato();
*/