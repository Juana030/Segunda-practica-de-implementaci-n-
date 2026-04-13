import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArbolBMas arbol = new ArbolBMas(4);

        int opcion;

        do {
            System.out.println("\n===== MENÚ ÁRBOL B+ =====");
            System.out.println("1. Insertar");
            System.out.println("2. Buscar");
            System.out.println("3. Eliminar");
            System.out.println("4. Recorrer rango");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Clave: ");
                    int c = sc.nextInt();
                    System.out.print("Valor: ");
                    String v = sc.next();

                    arbol.insertar(c, v);
                    break;

                case 2:
                    System.out.print("Clave: ");
                    int b = sc.nextInt();

                    String res = arbol.buscar(b);
                    System.out.println(res != null ? res : "No encontrado");
                    break;

                case 3:
                    System.out.print("Clave: ");
                    int e = sc.nextInt();

                    arbol.eliminar(e);
                    break;

                case 4:
                    System.out.print("Clave inicio: ");
                    int inicio = sc.nextInt();
                    System.out.print("Cantidad: ");
                    int n = sc.nextInt();

                    arbol.recorrerRango(inicio, n);
                    break;

            }

        } while (opcion != 5);

        sc.close();
    }
}
