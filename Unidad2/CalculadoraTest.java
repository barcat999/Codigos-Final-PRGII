import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculadoraTest{

    private Calculadora calc;

    @Before     //      se ejecuta ANTES de cada @Test para preparar un entorno limpio
    public void setUp(){
    
        calc = new Calculadora();
    
    }

    @Test       //      indica a JUnit que este método es un caso de prueba ejecutable
    public void testSumar(){
    
        int resultado = calc.sumar(2 , 3);       //     1. Preparar y Ejecutar (Arrange & Act)

        assertEquals(5 , resultado);        //      2. Verificar mediante aserción (Assert): (valorEsperado , valorObtenido)
    
    }

}