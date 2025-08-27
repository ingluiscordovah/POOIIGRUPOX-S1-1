
package actividad1;


public class Circulo {
    // Variables de instancia privadas
    private double radio;
    private String color;

    // Valores por defecto
    private static final double RADIO_DEFAULT = 12.5;
    private static final String COLOR_DEFAULT = "azul";

    // Constructor por defecto (sin argumentos)
    public Circulo() {
        this.radio = RADIO_DEFAULT;
        this.color = COLOR_DEFAULT;
    }

    // Constructor sobrecargado (recibe radio como argumento)
    public Circulo(double radio) {
        this.radio = radio;
        this.color = COLOR_DEFAULT;
    }

    // Constructor sobrecargado con radio y color (para el punto j)
    public Circulo(double radio, String color) {
        this.radio = radio;
        this.color = color;
    }

    // Getter del radio
    public double getRadio() {
        return this.radio;
    }

    // Setter del radio
    public void setRadio(double radio) {
        this.radio = radio;
    }

    // Getter del color
    public String getColor() {
        return this.color;
    }

    // Setter del color
    public void setColor(String color) {
        this.color = color;
    }

    // Método para calcular el área
    public double getArea() {
        return this.radio * this.radio * Math.PI;
    }

    // Método toString()
    @Override
    public String toString() {
        return "Círculo [radio=" + radio + ", color=" + color + ", área=" + getArea() + "]";
    }
}
