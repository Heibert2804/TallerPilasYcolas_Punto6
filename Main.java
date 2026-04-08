import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Metodos met = new Metodos();

        System.out.print("Filas: ");
        int n = sc.nextInt();

        System.out.print("Columnas: ");
        int m = sc.nextInt();

        Matriz mat = new Matriz(n, m);
        met.llenarMatriz(mat);

        int opcion;

        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Suma de filas (Pila + Promedio)");
            System.out.println("2. Suma de columnas (Raíz cuadrada)");
            System.out.println("3. Multiplicación de matrices");
            System.out.println("0. Salir");

            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    met.sumaFilas(mat);
                    break;

                case 2:
                    met.sumaColumnas(mat);
                    break;

                case 3:
                    System.out.println("\n--- MATRIZ B ---");
                    Matriz matB = new Matriz(mat.getM(), mat.getN());
                    met.llenarMatriz(matB);
                    met.multiplicarMatrices(mat, matB);
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);

        sc.close();
    }
}