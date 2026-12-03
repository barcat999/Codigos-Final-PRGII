class Carta implements Comparable<Carta>{       //      interfaz Comparable (Orden Natural)

    int numero;
    String palo;

    public Carta(int numero , String palo){
    
        this.numero = numero;
        this.palo = palo;
        
    }

    @Override
    public int compareTo(Carta otra){
    
        return Integer.compare(this.numero , otra.numero);       //      devuelve negativo si es menor , cero si igual , positivo si mayor 
        
    }
    
}

class OrdenPorPalo implements Comparator<Carta>{        //      interfaz Comparator (Orden Alternativo: por palo)

    @Override
    public int compare(Carta c1 , Carta c2){
    
        return c1.palo.compareTo(c2.palo);
        
    }
    
}