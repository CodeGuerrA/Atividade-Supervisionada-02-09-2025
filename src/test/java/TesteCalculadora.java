

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.mycompany.calculadoratesteunidade.MinhaCalculadora;

import static org.junit.jupiter.api.Assertions.*;

public class TesteCalculadora {
    private MinhaCalculadora minhaCalculadora;
    
    public TesteCalculadora() {
    }
    
    @BeforeAll
    public static void inicializarClasse() {
    }
    
    @AfterAll
    public static void finalizarClasse() {
    }
    
    @BeforeEach
    public void setUp() {
        minhaCalculadora = new MinhaCalculadora();
    }
    
    @AfterEach
    public void tearDown() {
        minhaCalculadora = null;
    }
    
    @Test
    public void testeSoma() {
        int resultado = minhaCalculadora.somar();
        assertEquals(5, resultado);
    }
}
