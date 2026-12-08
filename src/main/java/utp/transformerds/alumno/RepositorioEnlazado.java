package utp.transformerds.alumno;

import utp.transformerds.data.Muestra;
import utp.transformerds.ds.Estructuras;

/** Lista simplemente enlazada que conserva el orden de inserción de las muestras. */
public final class RepositorioEnlazado implements Estructuras.Repositorio {
    private static final class Nodo {
        final Muestra muestra;
        Nodo siguiente;
        Nodo(Muestra muestra) { this.muestra = muestra; }
    }

    private Nodo cabeza;
    private Nodo cola;
    private int cantidad;

    @Override
    public boolean insertar(Muestra muestra) {
        if (buscar(muestra.id()) != null) return false;
        Nodo nuevo = new Nodo(muestra);
        if (cabeza == null) cabeza = nuevo;
        else cola.siguiente = nuevo;
        cola = nuevo;
        cantidad++;
        return true;
    }

    @Override
    public Muestra buscar(String id) {
        for (Nodo actual = cabeza; actual != null; actual = actual.siguiente) {
            if (actual.muestra.id().equals(id)) return actual.muestra;
        }
        return null;
    }

    @Override
    public boolean eliminar(String id) {
        Nodo anterior = null;
        Nodo actual = cabeza;
        while (actual != null && !actual.muestra.id().equals(id)) {
            anterior = actual;
            actual = actual.siguiente;
        }
        if (actual == null) return false;
        if (anterior == null) cabeza = actual.siguiente;
        else anterior.siguiente = actual.siguiente;
        if (actual == cola) cola = anterior;
        cantidad--;
        if (cantidad == 0) cabeza = cola = null;
        return true;
    }

    @Override public int cantidad() { return cantidad; }

    @Override
    public Muestra[] recorrer() {
        Muestra[] resultado = new Muestra[cantidad];
        int i = 0;
        for (Nodo actual = cabeza; actual != null; actual = actual.siguiente) resultado[i++] = actual.muestra;
        return resultado;
    }
}
