package es.gva.edu.pertusa.efrem.tarea54;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TrianguloTest {
    private static final double DELTA = 1e-9;

    @Test
    void calculaTrianguloRectangulo() {
        Triangulo triangulo = new Triangulo(3, 4);
        assertEquals(6, triangulo.calcularArea(), DELTA);
        assertEquals(12, triangulo.calcularPerimetro(), DELTA);
    }
}
