package dif_e_Integracion;

public class TrapecioCompuesto {

    public static double h;

    // Método para calcular h
    public static void calcularH(double a, double b, int n) {
        h = (b - a) / n;
    }

    // Función de prueba a integrar (puedes cambiarla según lo que requieras en tu reporte)
    public static double funcion(double x) {
        // Ejemplo: f(x) = x^2 * exp(x) o una función polinómica simple como x * x + 1
        return x * x + 1;
    }

    public static double integrar(double a, double b, int n) {
        calcularH(a, b, n);
        double suma = 0.5 * (funcion(a) + funcion(b));

        for (int k = 1; k < n; k++) {
            double xk = a + k * h;
            suma += funcion(xk);
        }

        return h * suma;
    }
}