# Práctica: Implementación de Simpson 1/3 Compuesto y Análisis Comparativo

Repositorio correspondiente a la Unidad 4 de **Métodos Numéricos** del Instituto Tecnológico Superior de Xalapa (ITSX)[span_0](start_span)[span_0](end_span)[span_1](start_span)[span_1](end_span).

## Descripción del Proyecto
Este proyecto implementa en Java el método numérico de **Simpson 1/3 Compuesto**[span_2](start_span)[span_2](end_span) para la aproximación de integrales definidas utilizando una estructura modular con control de tolerancia[span_3](start_span)[span_3](end_span), complementando los conceptos vistos previamente con el método del Trapecio Compuesto[span_4](start_span)[span_4](end_span).

## Estructura del Proyecto
El código fuente se encuentra organizado dentro del paquete `dif_e_Integracion`:
- `Main.java`: Clase principal para ejecutar las pruebas y mostrar los resultados en consola.
- `SimpsonCompuesto.java`: Implementación de la regla de Simpson 1/3 con iteración y ajuste automático por tolerancia[span_5](start_span)[span_5](end_span).
- `TrapecioCompuesto.java`: Implementación base del método del trapecio y funciones de apoyo[span_6](start_span)[span_6](end_span).

## Instrucciones de Compilación y Ejecución

### Desde la Terminal (Línea de comandos):
1. Asegúrate de tener instalado un JDK compatible (Java 17 o superior).
2. Ubícate en la carpeta raíz del proyecto y compila las clases:
   ```bash
   javac src/dif_e_Integracion/*.java

Ejecuta la clase principal:

java -cp src dif_e_Integracion.Main

Desde IntelliJ IDEA:
- Abre el proyecto en IntelliJ IDEA.
- Navega hasta la clase Main.java dentro del paquete dif_e_Integracion.
- Haz clic en el botón de ejecución verde (Run) ubicado al lado de la clase o presiona Shift + F10.

Ejemplo de Salida en Consola

=== PRUEBA DE MÉTODOS NUMÉRICOS ===
Resultado con Simpson 1/3 Compuesto: 4.666666666666666
Resultado con Trapecio Compuesto (n=100): 4.6668

Process finished with exit code 0