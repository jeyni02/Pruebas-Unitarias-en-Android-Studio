package ni.edu.uam.practicapruebasunitarias

import ni.edu.uam.practicapruebasunitarias.model.Calculadora
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraTest {

    private val calculadora = Calculadora()

    @Test
    fun verificarSuma() {
        assertEquals(8, calculadora.sumar(5,3))
    }

    @Test
    fun verificarResta() {
        assertEquals(2, calculadora.restar(5,3))
    }

    @Test
    fun verificarMultiplicacion() {
        assertEquals(15, calculadora.multiplicar(5,3))
    }

    @Test
    fun verificarDivision() {
        assertEquals(2, calculadora.dividir(6,3))
    }

    @Test
    fun verificarNumerosNegativos() {
        assertEquals(-8, calculadora.sumar(-5,-3))
    }

    @Test
    fun pruebaFallidaIntencional() {

        val calculadora = Calculadora()

        val resultado = calculadora.sumar(5, 3)

        assertEquals(10, resultado)
    }
}