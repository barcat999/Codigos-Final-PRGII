public class Cuenta{
    
    private double saldo;
    
    public Cuenta(double saldo){
        
        this.saldo = saldoInicial;      //      ocultamiento: nadie lo toca directo desde afuera
        
    }
    
    public void depositar(double monto){
        
        if(monto > 0) this.saldo += monto;
        
    }
    
    public void transferir(Cuenta destino , double monto){
        
        this.saldo -= monto;
        destino.depositar(monto); // paso de msjs: receptor.mensaje(argumento)
        
    }
    
}