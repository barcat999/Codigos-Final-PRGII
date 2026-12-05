/*CLASE INTERNA*/

public class ClaseInterna{

    private String datoPrivado = "Hola desde Externa";

    public class Miembro{       //      1. CLASE INTERNA MIEMBRO (al nivel de los atributos)
    
        public void saludar(){
    
            System.out.println(datoPrivado);        // Accede directo a 'private'
    
        }
    
    }

    public void ejecutar(){

        String varLocal = "Soy efectivamente final";        // No se vuelve a modificar

        class Local{        //      2. CLASE INTERNA LOCAL (adentro de un método)

            public void mostrar(){

                System.out.println(datoPrivado + " - " + varLocal);
            
            }

        }
        
        new Local().mostrar();

        Runnable r1 = new Runnable(){       //      3. CLASE ANÓNIMA (sin nombre, declara e instancia al vuelo)
        
            @Override
        
            public void run(){
        
                System.out.println("Ejecutando con Clase Anónima");
        
            }
        
        };

        Runnable r2 = () -> System.out.println("Ejecutando con Lambda");        //      4. EXPRESIÓN LAMBDA (reemplaza la anónima porque Runnable tiene 1 solo método)

        r1.run();
        r2.run();
    
    }

}