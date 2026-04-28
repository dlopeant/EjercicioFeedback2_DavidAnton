package Ejercicio3;

import complejidad.Cronometro;
import complejidad.MetodosPrueba;

public class PruebaComplejidad {
    public static void main(String[] args) {
        MetodosPrueba metodos = new MetodosPrueba();
        Cronometro reloj = new Cronometro();

        // Elige el tamaño del problema (n)
        // Prueba con valores pequeños primero (ej: 10, 50, 100)
        int[] valoresN = {10, 50, 100};

        for (int n : valoresN) {
            reloj.inicia();
            metodos.m2(n); // Cambia m2 por m1, m3, m4, m5, etc.
            reloj.termina();

            System.out.println("Tiempo para n=" + n + ": " + reloj.tiempo() + " ms");
        }
    }
}