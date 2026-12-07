package es.gva.edu.pertusa.efrem.tarea54;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CuadradoTest {
    private static final double DELTA = 1e-9;

    @Test
    void calculaAreaYPerimetro() {
        Cuadrado cuadrado = new Cuadrado(8);
        assertEquals(64, cuadrado.calcularArea(), DELTA);
        assertEquals(32, cuadrado.calcularPerimetro(), DELTA);
    }

    @Test
    void normalizaLadosNegativos() {
        Cuadrado cuadrado = new Cuadrado(-5);
        assertEquals(0, cuadrado.getLado(), DELTA);
    }
}
