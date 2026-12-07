package es.gva.edu.pertusa.efrem.tarea54;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CirculoTest {
    private static final double DELTA = 1e-9;

    @Test
    void calculaAreaYPerimetro() {
        Circulo circulo = new Circulo(2);
        assertEquals(4 * Math.PI, circulo.calcularArea(), DELTA);
        assertEquals(4 * Math.PI, circulo.calcularPerimetro(), DELTA);
    }
}
