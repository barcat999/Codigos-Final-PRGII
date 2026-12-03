/*Principio de Diseño S.O.L.I.D*/

// S (Single Responsibility): Esta clase SOLO modela los datos del mensaje (no envía ni guarda)
class Mensaje{

    private String texto;

    public Mensaje(String texto){ 
        
        this.texto = texto; 
    
    }

    public String getTexto(){ 
        
        return texto; 
    
    }

}

// I (Interface Segregation): Interfaces pequeñas y específicas en vez de una interfaz "gorda"
interface Notificable{

    void enviar(Mensaje msg);

}

interface Auditable{

    void registrarLog(String detalle);

}

// O (Open/Closed): Abierto a extensión (puedo crear WhatsApp sin tocar código existente)
class Email implements Notificable , Auditable{

    @Override
    public void enviar(Mensaje msg){

        System.out.println("Enviando Email: " + msg.getTexto());

    }
    @Override
    public void registrarLog(String detalle){

        System.out.println("Log Email: " + detalle);

    }

}

class SMS implements Notificable { // No se ve obligado a implementar Auditable

    @Override
    public void enviar(Mensaje msg){

        System.out.println("Enviando SMS: " + msg.getTexto());

    }

}

// D (Dependency Inversion): Depende de la abstracción (Notificable), no de Email o SMS
class ServicioAlertas{

    private Notificable canal;

    public ServicioAlertas(Notificable canal){

        this.canal = canal;

    }

    public void notificar(Mensaje m){

        canal.enviar(m);

    }

}

// L (Liskov Substitution): Cualquier implementación de Notificable reemplaza a otra sin romper el flujo
public class SolidDemo{

    public static void main(String[] args){
        Mensaje m = new Mensaje("Final aprobado");

        ServicioAlertas alerta1 = new ServicioAlertas(new Email());
        alerta1.notificar(m);

        ServicioAlertas alerta2 = new ServicioAlertas(new SMS()); // Sustitución válida
        alerta2.notificar(m);
        
    }

}