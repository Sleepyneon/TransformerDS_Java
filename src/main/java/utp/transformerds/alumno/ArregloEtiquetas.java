package utp.transformerds.alumno;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import utp.transformerds.ds.Estructuras;

/** Codifica etiquetas según el orden definido por el arreglo de clases. */
public final class ArregloEtiquetas implements Estructuras.Etiquetas {
    @Override
    public int[] codificar(String[] clases, String[] etiquetas) {
        Map<String, Integer> indices = new HashMap<>();
        for (int i = 0; i < clases.length; i++) {
            if (clases[i] == null || indices.putIfAbsent(clases[i], i) != null)
                throw new IllegalArgumentException("El arreglo de clases contiene etiquetas nulas o repetidas.");
        }
        int[] resultado = new int[etiquetas.length];
        Set<String> vistas = new HashSet<>();
        for (int i = 0; i < etiquetas.length; i++) {
            Integer indice = indices.get(etiquetas[i]);
            if (indice == null || !vistas.add(etiquetas[i]))
                throw new IllegalArgumentException("Etiqueta desconocida o repetida: " + etiquetas[i]);
            resultado[i] = indice;
        }
        return resultado;
    }
}
