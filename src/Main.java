import java.util.Scanner;


public class Main {
    public static Scanner sc = new Scanner(System.in);
    public static ABB arbol = new ABB();
    public static int opc = 0;

    public static void main(String[] args) {
        do {
            try {
                System.out.println("\n---- ÁRBOL BINARIO DE BÚSQUEDA ----");
                System.out.println("1. Insertar");
                System.out.println("2. Mostrar");
                System.out.println("3. Buscar");
                System.out.println("4. Eliminar");
                System.out.println("5. Modificar");
                System.out.println("6. Inicializar / Borrar");
                System.out.println("7. Créditos");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");

                opc = sc.nextInt();
                sc.nextLine();

                switch (opc) {
                    case 1:
                        insertarElemento();
                        pausar();
                        break;
                    case 2:
                        mostrarArbol();
                        pausar();
                        break;
                    case 3:
                        buscarElemento();
                        pausar();
                        break;
                    case 4:
                        eliminarElemento();
                        pausar();
                        break;
                    case 5:
                        modificarElemento();
                        pausar();
                        break;
                    case 6:
                        inicializarArbol();
                        pausar();
                        break;
                    case 7:
                        Creditos();
                        pausar();
                        break;
                    case 0:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Seleccione una opción del menú.");
                        pausar();
                }

            } catch (Exception e) {
                sc.nextLine();
                System.out.println("Ingrese un dato válido.");
                pausar();
            }
        } while (opc != 0);
    }

    public static void insertarElemento() {
        System.out.print("Ingrese la palabra a insertar: ");
        String palabra = sc.nextLine();
        arbol.insertar(palabra);
        System.out.println("Palabra \"" + palabra + "\" insertada correctamente.");
    }

    public static void mostrarArbol() {
        if (arbol.estaVacio()) {
            System.out.println("El árbol está vacío. No hay elementos para mostrar.");
            return;
        }

        System.out.println("\nSeleccione el recorrido:");
        System.out.println("1. PreOrder");
        System.out.println("2. InOrder");
        System.out.println("3. PostOrder");
        System.out.print("Opción: ");

        try {
            int rec = sc.nextInt();
            sc.nextLine();

            switch (rec) {
                case 1:
                    System.out.print("PreOrder: ");
                    arbol.preOrder();
                    break;
                case 2:
                    System.out.print("InOrder: ");
                    arbol.inOrder();
                    break;
                case 3:
                    System.out.print("PostOrder: ");
                    arbol.postOrder();
                    break;
                default:
                    System.out.println("Seleccione un recorrido válido.");
            }
        } catch (Exception e) {
            sc.nextLine();
            System.out.println("Ingrese un dato válido.");
        }
    }

    public static void buscarElemento() {
        System.out.print("Ingrese la palabra a buscar: ");
        String palabra = sc.nextLine();
        int nivel = arbol.buscarNivel(palabra);

        if (nivel != -1) {
            System.out.println("La palabra \"" + palabra + "\" se encontró en el nivel " + nivel + " (raíz = nivel 0).");
        } else {
            System.out.println("La palabra \"" + palabra + "\" no se encuentra en el árbol.");
        }
    }

    public static void eliminarElemento() {
        System.out.print("Ingrese la palabra a eliminar: ");
        String palabra = sc.nextLine();

        if (arbol.eliminar(palabra) != null) {
            System.out.println("Palabra \"" + palabra + "\" eliminada correctamente.");
        } else {
            System.out.println("No se encontró la palabra \"" + palabra + "\". No procede la operación.");
        }
    }

    public static void modificarElemento() {
        System.out.print("Ingrese la palabra a modificar: ");
        String palabraVieja = sc.nextLine();

        if (arbol.buscarNodo(palabraVieja) == null) {
            System.out.println("No se encontro \"" + palabraVieja + "\".");
            return;
        }

        System.out.print("Ingrese la nueva palabra: ");
        String palabraNueva = sc.nextLine();
        arbol.modificar(palabraVieja, palabraNueva);
        System.out.println("Palabra modificada correctamente.");
    }

    public static void inicializarArbol() {
        arbol.liberar();
        System.out.println("Árbol inicializado.");
    }

    public static void pausar() {
        System.out.print("\nPresione Enter para continuar...");
        sc.nextLine();
    }

    public static void Creditos() {
        System.out.println("------- CRÉDITOS -------");
        System.out.println("Materia: Estructura de Datos");
        System.out.println("Francisco Iván Villarreal Echeverría 25420016");
        System.out.println("Erika Renata Martínez González 25430048");
        System.out.println("Nelly Sofia Martínez González 24420002");
    }
}

