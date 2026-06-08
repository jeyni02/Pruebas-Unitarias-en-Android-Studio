package ni.edu.uam.practicapruebasunitarias

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraTest {

    @Test
    fun verificarSuma() {

        val calculadora = `Calculadora.kt`()

        val resultado = calculadora.sumar(5, 3)

        assertEquals(8, resultado)
    }
}
