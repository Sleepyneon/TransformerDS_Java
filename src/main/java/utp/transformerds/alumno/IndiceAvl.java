package utp.transformerds.alumno;

import java.util.ArrayList;
import java.util.List;
import utp.transformerds.ds.Estructuras;
import utp.transformerds.ds.Resultado;

/** Árbol AVL: ABB que actualiza alturas y se rebalancea tras insertar y borrar. */
public final class IndiceAvl implements Estructuras.Indice {
    private static final class Nodo {
        Resultado valor;
        Nodo izquierdo, derecho;
        int altura = 1;
        Nodo(Resultado valor) { this.valor = valor; }
    }
    private Nodo raiz;
    private int cantidad;

    @Override public boolean insertar(Resultado resultado) {
        if (buscar(resultado.id()) != null) return false;
        raiz = insertar(raiz, resultado);
        cantidad++;
        return true;
    }
    private Nodo insertar(Nodo nodo, Resultado resultado) {
        if (nodo == null) return new Nodo(resultado);
        if (resultado.id() < nodo.valor.id()) nodo.izquierdo = insertar(nodo.izquierdo, resultado);
        else nodo.derecho = insertar(nodo.derecho, resultado);
        return balancear(actualizar(nodo));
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
        raiz = eliminar(raiz, id);
        cantidad--;
        return true;
    }
    private Nodo eliminar(Nodo nodo, long id) {
        if (id < nodo.valor.id()) nodo.izquierdo = eliminar(nodo.izquierdo, id);
        else if (id > nodo.valor.id()) nodo.derecho = eliminar(nodo.derecho, id);
        else {
            if (nodo.izquierdo == null) return nodo.derecho;
            if (nodo.derecho == null) return nodo.izquierdo;
            Nodo sucesor = minimo(nodo.derecho);
            nodo.valor = sucesor.valor;
            nodo.derecho = eliminar(nodo.derecho, sucesor.valor.id());
        }
        return balancear(actualizar(nodo));
    }
    private Nodo minimo(Nodo nodo) { while (nodo.izquierdo != null) nodo = nodo.izquierdo; return nodo; }

    private int altura(Nodo nodo) { return nodo == null ? 0 : nodo.altura; }
    private Nodo actualizar(Nodo nodo) {
        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
        return nodo;
    }
    private int factor(Nodo nodo) { return altura(nodo.izquierdo) - altura(nodo.derecho); }
    private Nodo balancear(Nodo nodo) {
        int balance = factor(nodo);
        if (balance > 1) {
            if (factor(nodo.izquierdo) < 0) nodo.izquierdo = rotarIzquierda(nodo.izquierdo);
            return rotarDerecha(nodo);
        }
        if (balance < -1) {
            if (factor(nodo.derecho) > 0) nodo.derecho = rotarDerecha(nodo.derecho);
            return rotarIzquierda(nodo);
        }
        return nodo;
    }
    private Nodo rotarDerecha(Nodo y) {
        Nodo x = y.izquierdo, medio = x.derecho;
        x.derecho = y; y.izquierdo = medio;
        actualizar(y); actualizar(x);
        return x;
    }
    private Nodo rotarIzquierda(Nodo x) {
        Nodo y = x.derecho, medio = y.izquierdo;
        y.izquierdo = x; x.derecho = medio;
        actualizar(x); actualizar(y);
        return y;
    }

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
}
