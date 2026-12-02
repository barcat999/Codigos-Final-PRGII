public interface Volador{
    
    void volar(); // Contrato (public abstract implícito)

}

public class Pajaro implements Volador{

    @Override
    public void volar() {

        System.out.println("Vuela batiendo alas");
        
    }

}

public class Avion implements Volador{

    @Override
    public void volar(){

        System.out.println("Vuela con turbinas");

    }

}