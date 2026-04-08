import java.util.*;

public class Metodos {

    Scanner sc = new Scanner(System.in);

    // 🔹 Llenar matriz
    public void llenarMatriz(Matriz mat) {
        for (int i = 0; i < mat.getN(); i++) {
            for (int j = 0; j < mat.getM(); j++) {
                System.out.print("[" + i + "][" + j + "]: ");
                mat.setDato(i, j, sc.nextInt());
            }
        }
    }

    // 🔹 1. Suma filas + promedio (pila)
    public void sumaFilas(Matriz mat) {
        Stack<Integer> pila = new Stack<>();
        int[][] datos = mat.getDatos();

        double sumaTotal = 0;

        for (int i = 0; i < mat.getN(); i++) {
            int suma = 0;
            for (int j = 0; j < mat.getM(); j++) {
                suma += datos[i][j];
            }
            pila.push(suma);
            sumaTotal += suma;
        }

        double promedio = sumaTotal / mat.getN();

        System.out.println("Pila (suma filas): " + pila);
        System.out.println("Promedio filas: " + promedio);
    }

    // 🔹 2. Suma columnas + raíz
    public void sumaColumnas(Matriz mat) {
        int[][] datos = mat.getDatos();

        for (int j = 0; j < mat.getM(); j++) {
            int suma = 0;
            for (int i = 0; i < mat.getN(); i++) {
                suma += datos[i][j];
            }

            double raiz = Math.sqrt(suma);

            System.out.println("Columna " + j + " suma: " + suma + " raíz: " + raiz);
        }
    }

    // 🔹 3. Multiplicación matrices → pila
    public void multiplicarMatrices(Matriz a, Matriz b) {
        if (a.getM() != b.getN()) {
            System.out.println("No se pueden multiplicar");
            return;
        }

        Stack<Integer> pila = new Stack<>();

        int[][] A = a.getDatos();
        int[][] B = b.getDatos();

        int[][] resultado = new int[a.getN()][b.getM()];

        for (int i = 0; i < a.getN(); i++) {
            for (int j = 0; j < b.getM(); j++) {
                int suma = 0;
                for (int k = 0; k < a.getM(); k++) {
                    suma += A[i][k] * B[k][j];
                }
                resultado[i][j] = suma;
                pila.push(suma);
            }
        }

        System.out.println("Resultado en pila: " + pila);
    }
}