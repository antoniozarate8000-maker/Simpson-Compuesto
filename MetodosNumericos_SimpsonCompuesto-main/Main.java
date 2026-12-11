package dif_e_Integracion;

public class Main {
    public static void main(String[] args) {
        double a = 0.0; // Límite inferior
        double b = 2.0; // Límite superior
        double tolerancia = 0.0001;

        System.out.println("=== PRUEBA DE MÉTODOS NUMÉRICOS ===");
        double resultadoSimpson = SimpsonCompuesto.integrarConTolerancia(a, b, tolerancia);
        System.out.println("Resultado con Simpson 1/3 Compuesto: " + resultadoSimpson);

        double resultadoTrapecio = TrapecioCompuesto.integrar(a, b, 100);
        System.out.println("Resultado con Trapecio Compuesto (n=100): " + resultadoTrapecio);
    }
}