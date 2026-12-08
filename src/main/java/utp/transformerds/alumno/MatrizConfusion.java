package utp.transformerds.alumno;

import utp.transformerds.ds.Estructuras;

/** Acumula una matriz de confusión simple o las cuatro cuentas por clase multietiqueta. */
public final class MatrizConfusion implements Estructuras.Matriz {
    private final int[][] celdas;
    private final boolean multi;

    public MatrizConfusion(int clases, boolean multi) {
        if (clases < 1) throw new IllegalArgumentException("La matriz requiere al menos una clase.");
        this.celdas = new int[clases][multi ? 4 : clases];
        this.multi = multi;
    }

    @Override
    public void registrar(int[] reales, int[] predichas) {
        if (reales == null || predichas == null) throw new IllegalArgumentException("Los índices no pueden ser nulos.");
        if (!multi) {
            if (reales.length != 1 || predichas.length != 1)
                throw new IllegalArgumentException("En modo simple se requiere exactamente un índice real y uno predicho.");
            validar(reales[0]); validar(predichas[0]);
            celdas[reales[0]][predichas[0]]++;
            return;
        }
        boolean[] real = new boolean[celdas.length];
        boolean[] predicha = new boolean[celdas.length];
        for (int indice : reales) { validar(indice); if (real[indice]) throw new IllegalArgumentException("Etiqueta real repetida."); real[indice] = true; }
        for (int indice : predichas) { validar(indice); if (predicha[indice]) throw new IllegalArgumentException("Etiqueta predicha repetida."); predicha[indice] = true; }
        for (int i = 0; i < celdas.length; i++) {
            if (real[i] && predicha[i]) celdas[i][3]++;      // TP
            else if (!real[i] && predicha[i]) celdas[i][1]++; // FP
            else if (real[i]) celdas[i][2]++;                // FN
            else celdas[i][0]++;                             // TN
        }
    }

    private void validar(int indice) {
        if (indice < 0 || indice >= celdas.length) throw new IllegalArgumentException("Índice de clase fuera de rango: " + indice);
    }

    @Override public int[][] copia() {
        int[][] copia = new int[celdas.length][];
        for (int i = 0; i < celdas.length; i++) copia[i] = celdas[i].clone();
        return copia;
    }
}
