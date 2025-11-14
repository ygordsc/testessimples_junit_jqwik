package org.infnet.tp1testes;

import net.jqwik.api.EdgeCasesMode;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.DoubleRange;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculoIMCTest {

    @Test
    public void testaValoresValidos() {
        assertDoesNotThrow(() -> CalculoIMC.calcularIMC(70, 1.75));
    }

    @Test
    public void testaValoresNegativos() {
        assertThrows(IllegalArgumentException.class,() -> CalculoIMC.calcularIMC(-70, -1.75));
    }

    @Test
    public void testaCaracteres() {
        assertThrows(IllegalArgumentException.class,() -> CalculoIMC.calcularIMC(Double.parseDouble("x"), Double.parseDouble("y")));
    }

    @Test
    public void testaCaracteresEspeciais() {
        assertThrows(IllegalArgumentException.class,() -> CalculoIMC.calcularIMC(Double.parseDouble("#"), Double.parseDouble("!")));
    }

    @Property (edgeCases = EdgeCasesMode.FIRST)
    public void testaLimitrofes(@ForAll @DoubleRange(min = 0.1, max = 500) double peso, @ForAll @DoubleRange(min = 0.5, max = 3.5) double altura) {
        assertDoesNotThrow(() -> CalculoIMC.calcularIMC(peso, altura));
    }

    @Property(edgeCases = EdgeCasesMode.FIRST)
    public void testaPesoForaDoLimite(
            @ForAll @DoubleRange(max = 0.09) double pesoBaixo,
            @ForAll @DoubleRange(min = 500.01) double pesoAlto,
            @ForAll @DoubleRange(min = 0.5, max = 3.5) double alturaValida) {

        assertThrows(IllegalArgumentException.class,
                () -> CalculoIMC.calcularIMC(pesoBaixo, alturaValida));

        assertThrows(IllegalArgumentException.class,
                () -> CalculoIMC.calcularIMC(pesoAlto, alturaValida));
    }

    @Property(edgeCases = EdgeCasesMode.FIRST)
    public void testaAlturaForaDoLimite(
            @ForAll @DoubleRange(min = 0.1, max = 500) double pesoValido,
            @ForAll @DoubleRange(max = 0.49) double alturaBaixa,
            @ForAll @DoubleRange(min = 3.51) double alturaAlta) {

        assertThrows(IllegalArgumentException.class,
                () -> CalculoIMC.calcularIMC(pesoValido, alturaBaixa));

        assertThrows(IllegalArgumentException.class,
                () -> CalculoIMC.calcularIMC(pesoValido, alturaAlta));
    }

}
