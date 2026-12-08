package utp.transformerds.alumno;

import utp.transformerds.ds.Estructuras;
import utp.transformerds.ds.Resultado;

/** Pila enlazada LIFO de resultados de inferencia. */
public final class PilaHistorial implements Estructuras.Pila {
    private static final class Nodo {
        final Resultado resultado;
        Nodo siguiente;
        Nodo(Resultado resultado, Nodo siguiente) { this.resultado = resultado; this.siguiente = siguiente; }
    }
    private Nodo cima;
    private int cantidad;

    @Override public void apilar(Resultado resultado) { cima = new Nodo(resultado, cima); cantidad++; }
    @Override public Resultado cima() { return cima == null ? null : cima.resultado; }
    @Override public Resultado desapilar() {
        if (cima == null) return null;
        Resultado resultado = cima.resultado;
        cima = cima.siguiente;
        cantidad--;
        return resultado;
    }
    @Override public int cantidad() { return cantidad; }
}
