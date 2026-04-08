public class Matriz {
    private int[][] datos;
    private int n, m;

    public Matriz(int n, int m) {
        this.n = n;
        this.m = m;
        datos = new int[n][m];
    }

    public int[][] getDatos() {
        return datos;
    }

    public int getN() {
        return n;
    }

    public int getM() {
        return m;
    }

    public void setDato(int i, int j, int valor) {
        datos[i][j] = valor;
    }
}