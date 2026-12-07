package es.gva.edu.pertusa.efrem.tarea54;

/** Implementación de un triángulo rectángulo. */
public final class Triangulo implements Figura {
    private final double base;
    private final double altura;

    public Triangulo(double base, double altura) {
        this.base = Math.max(0, base);
        this.altura = Math.max(0, altura);
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    @Override
    public double calcularArea() {
        return base * altura / 2;
    }

    @Override
    public double calcularPerimetro() {
        return base + altura + Math.hypot(base, altura);
    }
}
