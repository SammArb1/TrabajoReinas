

import java.util.Arrays;
import java.util.Collections;

public class SolverReinas {

    private final int[] reinas;
    private final boolean[] filasFijas;
    private int filaInicial;
    private int columnaInicial;

    public SolverReinas() {
        reinas = new int[8];
        filasFijas = new boolean[8];
        limpiarTablero();
    }

    public void limpiarTablero() {
        Arrays.fill(reinas, -1);
        Arrays.fill(filasFijas, false);
        filaInicial = -1;
        columnaInicial = -1;
    }

    public boolean colocarReinaInicial(int fila, int columna) {
        if (fila < 0 || fila > 7 || columna < 0 || columna > 7) {
            return false;
        }

        limpiarTablero();
        reinas[fila] = columna;
        filasFijas[fila] = true;
        filaInicial = fila;
        columnaInicial = columna;
        return true;
    }

    public boolean resolver() {
        return resolverDesdeFila(0);
    }

    private boolean resolverDesdeFila(int fila) {
        if (fila == 8) {
            return true;
        }

        if (filasFijas[fila]) {
            if (esSeguro(fila, reinas[fila])) {
                return resolverDesdeFila(fila + 1);
            }
            return false;
        }

        Integer[] columnas = {0, 1, 2, 3, 4, 5, 6, 7};
        Collections.shuffle(Arrays.asList(columnas));

        for (int columna : columnas) {
            if (esSeguro(fila, columna)) {
                reinas[fila] = columna;

                if (resolverDesdeFila(fila + 1)) {
                    return true;
                }

                reinas[fila] = -1;
            }
        }

        return false;
    }

    public boolean esSeguro(int fila, int columna) {
        for (int i = 0; i < 8; i++) {
            if (i == fila || reinas[i] == -1) {
                continue;
            }

            if (reinas[i] == columna) {
                return false;
            }

            if (Math.abs(i - fila) == Math.abs(reinas[i] - columna)) {
                return false;
            }
        }

        return true;
    }

    public int[] getReinas() {
        return reinas.clone();
    }

    public int getFilaInicial() {
        return filaInicial;
    }

    public int getColumnaInicial() {
        return columnaInicial;
    }
}