public class MainFiguras {
    public static void main(String[] args) {
        Figura[] figuras = new Figura[] {
            new Circulo("Círculo", 3.0),
            new Rectangulo("Rectángulo", 4.0, 5.0)
        };
        for (Figura f : figuras) {
            System.out.println(f.getNombre() + " área: " + f.calcularArea());
        }
    }
}
