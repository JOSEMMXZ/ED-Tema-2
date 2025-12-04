package com.josephsystems.ejerciciosrecursividad;

public class RecursividadController {

    // 1. Factorial
    public long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser ≥ 0");
        if (n == 0 || n == 1) return 1;
        return n * factorial(n - 1);
    }

    // 2. Fibonacci
    public long fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n debe ser ≥ 0");
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // 3. Imprimir números de 1 a n
    public void imprimirAsc(int n) {
        if (n > 0) {
            imprimirAsc(n - 1);
            System.out.print(n + " ");
        }
    }

    // 3b. Imprimir números de n a 1
    public void imprimirDesc(int n) {
        if (n > 0) {
            System.out.print(n + " ");
            imprimirDesc(n - 1);
        }
    }

    // 4a. Mínimo en arreglo
    public int minimo(int[] arr, int n) {
        if (n == 1) return arr[0];
        return Math.min(arr[n - 1], minimo(arr, n - 1));
    }

    // 4b. Posición del máximo
    public int posMax(int[] arr, int n) {
        if (n == 1) return 0;
        int pos = posMax(arr, n - 1);
        return arr[n - 1] > arr[pos] ? n - 1 : pos;
    }

    // 4c. Ordenar arreglo recursivo
    public void ordenar(int[] arr, int n) {
        if (n <= 1) return;
        int pos = posMax(arr, n);
        int tmp = arr[pos];
        arr[pos] = arr[n - 1];
        arr[n - 1] = tmp;
        ordenar(arr, n - 1);
    }

    // 5. Potencia
    public double potencia(double base, int exp) {
        if (exp == 0) return 1;
        if (exp > 0) return base * potencia(base, exp - 1);
        return 1 / potencia(base, -exp);
    }

    // 6. MCD
    public int mcd(int a, int b) {
        if (b == 0) return a;
        return mcd(b, a % b);
    }

    public boolean sonPrimosEntreSi(int a, int b) {
        return mcd(a, b) == 1;
    }

    // 7. Caminos posibles (saltos de 1 o 2)
    public int caminos(int n) {
        if (n == 0 || n == 1) return 1;
        return caminos(n - 1) + caminos(n - 2);
    }

    // 8. Función X(a,b) = a^b
    public long funcionX(int a, int b) {
        if (b == 0) return 1;
        return a * funcionX(a, b - 1);
    }

    // 11. Número de islas
    private static final int[] dx = {-1,-1,-1,0,0,1,1,1};
    private static final int[] dy = {-1,0,1,-1,1,-1,0,1};

    public int contarIslas(int[][] mapa) {
        boolean[][] visitado = new boolean[mapa.length][mapa[0].length];
        int cuenta = 0;
        for (int i=0; i<mapa.length; i++) {
            for (int j=0; j<mapa[0].length; j++) {
                if (mapa[i][j]==1 && !visitado[i][j]) {
                    dfsIsla(mapa, visitado, i, j);
                    cuenta++;
                }
            }
        }
        return cuenta;
    }

    private void dfsIsla(int[][] mapa, boolean[][] vis, int x, int y) {
        if (x<0 || y<0 || x>=mapa.length || y>=mapa[0].length) return;
        if (vis[x][y] || mapa[x][y]==0) return;
        vis[x][y] = true;
        for (int d=0; d<8; d++) {
            dfsIsla(mapa, vis, x+dx[d], y+dy[d]);
        }
    }

    // 12. MinMax
    public int[] minMax(int[] arr, int desde, int hasta) {
        if (desde == hasta) {
            return new int[]{arr[desde], arr[desde]};
        }
        int mid = (desde + hasta)/2;
        int[] izq = minMax(arr, desde, mid);
        int[] der = minMax(arr, mid+1, hasta);
        return new int[]{
                Math.min(izq[0], der[0]),
                Math.max(izq[1], der[1])
        };
    }
}
