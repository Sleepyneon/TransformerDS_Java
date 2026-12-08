package utp.transformerds.alumno;

import java.util.ArrayList;
import java.util.List;
import utp.transformerds.ds.Estructuras;
import utp.transformerds.ds.Resultado;

/** Árbol binario de búsqueda sin balanceo, indexado por Resultado.id(). */
public final class IndiceAbb implements Estructuras.Indice {
    private static final class Nodo {
        Resultado valor;
        Nodo izquierdo, derecho;
        Nodo(Resultado valor) { this.valor = valor; }
    }
    private Nodo raiz;
    private int cantidad;

    @Override public boolean insertar(Resultado resultado) {
        if (raiz == null) { raiz = new Nodo(resultado); cantidad++; return true; }
        Nodo actual = raiz;
        while (true) {
            if (resultado.id() == actual.valor.id()) return false;
            if (resultado.id() < actual.valor.id()) {
                if (actual.izquierdo == null) { actual.izquierdo = new Nodo(resultado); cantidad++; return true; }
                actual = actual.izquierdo;
            } else {
                if (actual.derecho == null) { actual.derecho = new Nodo(resultado); cantidad++; return true; }
                actual = actual.derecho;
            }
        }
    }

    @Override public Resultado buscar(long id) {
        Nodo actual = raiz;
        while (actual != null) {
            if (id == actual.valor.id()) return actual.valor;
            actual = id < actual.valor.id() ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    @Override public boolean eliminar(long id) {
        if (buscar(id) == null) return false;
        raiz = eliminarNodo(raiz, id);
        cantidad--;
        return true;
    }

    private Nodo eliminarNodo(Nodo nodo, long id) {
        if (id < nodo.valor.id()) nodo.izquierdo = eliminarNodo(nodo.izquierdo, id);
        else if (id > nodo.valor.id()) nodo.derecho = eliminarNodo(nodo.derecho, id);
        else {
            if (nodo.izquierdo == null) return nodo.derecho;
            if (nodo.derecho == null) return nodo.izquierdo;
            Nodo sucesor = minimo(nodo.derecho);
            nodo.valor = sucesor.valor;
            nodo.derecho = eliminarNodo(nodo.derecho, sucesor.valor.id());
        }
        return nodo;
    }

    private Nodo minimo(Nodo nodo) { while (nodo.izquierdo != null) nodo = nodo.izquierdo; return nodo; }
    @Override public Resultado[] enOrden() {
        List<Resultado> lista = new ArrayList<>(cantidad);
        recorrer(raiz, lista);
        return lista.toArray(Resultado[]::new);
    }
    private void recorrer(Nodo nodo, List<Resultado> lista) {
        if (nodo == null) return;
        recorrer(nodo.izquierdo, lista); lista.add(nodo.valor); recorrer(nodo.derecho, lista);
    }
    @Override public int cantidad() { return cantidad; }
    @Override public int altura() { return altura(raiz); }
    private int altura(Nodo nodo) { return nodo == null ? 0 : 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho)); }
}
