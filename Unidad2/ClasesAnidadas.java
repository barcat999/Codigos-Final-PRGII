/*CLASES ANIDADAS*/

public class Externa{
    
    private String secreto = "Dato privado";
    private static String infoEstatica = "Dato de clase";
    
    public class Interna{       //      A. CLASE INTERNA (Inner Class): Asociada a una instancia de Externa
        
        public void mostrar(){
            
            System.out.println(secreto);        //      accede directo a los atributos 'private' de la clase externa
            
        }
        
    }

    public static class EstaticaAnidada{        //      B. CLASE ANIDADA ESTATICA: no necesita instancia de Externa
        
        public void mostrar(){
            
            System.out.println(infoEstatica);       //      solo accede a miembros static
        
        }
        
    }

    public void probarAnonima(){        //      C. CLASE ANONIMA: declara e instancia al vuelo (sin nombre)
        
        Runnable tarea = new Runnable(){
            
            @Override
            public void run(){
                
                System.out.println("Ejecutando desde clase anonima");
                
            }
            
        };
        
        tarea.run();
        
    }
    
}

//      como se instancian desde afuera (en el main):
Externa ext = new Externa();
Externa.Interna in = ext.new Interna();     //      requiere objeto 'ext'
Externa.EstaticaAnidada est = new Externa.EstaticaAnidada();        //      directo con la clase