public class Cafetera{     // 1. ENCAPSULACIÓN: Reúne datos (estado) y métodos (comportamiento) en una sola unidad

    private int nivelAgua;      // 2. OCULTAMIENTO DE LA INFORMACIÓN: 'private' restringe el acceso directo al estado
                                //      Evita estados inválidos desde afuera (ej: cafetera.nivelAgua = -50)

    public Cafetera(int aguaInicial){

        this.nivelAgua = aguaInicial;

    }

    public void prepararCafe(){     //      3. ABSTRACCIÓN: Expone solo lo esencial ("¿QUÉ hace?") para el usuario
                                    //      e ignora detalles irrelevantes o complejos ("¿CÓMO lo hace?")
                                
        if(nivelAgua >= 100){
          
            calentarAgua();     //      Delega la complejidad interna
            this.nivelAgua -= 100;
          
            System.out.println("Café listo");
        
        }
        
    }

    private void calentarAgua(){        //      OCULTAMIENTO: Método auxiliar privado (detalle de implementación interno)
        
        System.out.println("Calentando resistencia...");
    
    }

}