
package actividad1;


public class CirculoTest {
    public static void main(String[] args) {
        // Usando constructor por defecto
        Circulo c1 = new Circulo();
        System.out.println("Radio (por defecto): " + c1.getRadio());
        System.out.println("Área (por defecto): " + c1.getArea());

        // Usando constructor sobrecargado
        Circulo c2 = new Circulo(6.55);
        System.out.println("Radio (6.55): " + c2.getRadio());
        System.out.println("Área (6.55): " + c2.getArea());
    }
}
