package es.gva.edu.pertusa.efrem.tarea54;

/** Implementación de una figura geométrica de tipo círculo. */
public final class Circulo implements Figura {
    private final double radio;

    public Circulo(double radio) {
        this.radio = Math.max(0, radio);
    }

    public double getRadio() {
        return radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}
