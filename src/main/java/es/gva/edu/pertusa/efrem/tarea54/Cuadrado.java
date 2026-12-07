package es.gva.edu.pertusa.efrem.tarea54;

/** Implementación de una figura geométrica de tipo cuadrado. */
public final class Cuadrado implements Figura {
    private double lado;

    public Cuadrado(double lado) {
        setLado(lado);
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = Math.max(0, lado);
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }

    @Override
    public String toString() {
        return "Cuadrado{lado=" + lado + '}';
    }
}
