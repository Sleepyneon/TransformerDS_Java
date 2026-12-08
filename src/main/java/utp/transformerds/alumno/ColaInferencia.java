package utp.transformerds.alumno;

import utp.transformerds.ds.Estructuras;
import utp.transformerds.ds.Solicitud;

/** Cola enlazada FIFO para solicitudes pendientes de inferencia. */
public final class ColaInferencia implements Estructuras.Cola {
    private static final class Nodo {
        final Solicitud solicitud;
        Nodo siguiente;
        Nodo(Solicitud solicitud) { this.solicitud = solicitud; }
    }
    private Nodo frente;
    private Nodo fin;
    private int cantidad;

    @Override public void encolar(Solicitud solicitud) {
        Nodo nuevo = new Nodo(solicitud);
        if (fin == null) frente = nuevo;
        else fin.siguiente = nuevo;
        fin = nuevo;
        cantidad++;
    }
    @Override public Solicitud frente() { return frente == null ? null : frente.solicitud; }
    @Override public Solicitud desencolar() {
        if (frente == null) return null;
        Solicitud resultado = frente.solicitud;
        frente = frente.siguiente;
        cantidad--;
        if (frente == null) fin = null;
        return resultado;
    }
    @Override public int cantidad() { return cantidad; }
}
