import java.util.Scanner;


public class Main {
    public static Scanner sc=new Scanner(System.in);
    public static ABB arbol = new ABB();
    public static int opc=0;
    public static void main(String[] args) {
        do{
            try{
                System.out.println("===== LISTA DOBLE CON PRIORIDADES =====");
                System.out.println("1. Insertar");
                System.out.println("2. Mostrar");
                System.out.println("3. Buscar");
                System.out.println("4. Eliminar");
                System.out.println("5. Modificar");
                System.out.println("6. Inicializar");
                System.out.println("7. Créditos");
                System.out.println("0. Salir");
                System.out.println("Seleccione una opción:");

                opc = sc.nextInt();
                sc.nextLine();
                switch (opc){
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    case 4:
                        break;
                    case 5:
                        break;
                    case 6:
                        break;
                    case 7:
                        break;
                    case 0:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Seleccione una opción del menú.");
                }

            } catch (Exception e) {
                sc.nextLine();
                System.out.println("Ingrese un dato válido.");
            }
        }while (opc!=0);
    }



    public static void Creditos() {
        System.out.println("------- CRÉDITOS -------");
        System.out.println("Materia: Estructura de Datos");
        System.out.println("Francisco Iván Villarreal Echeverría 25420016");
        System.out.println("Erika Renata Martínez González 25430048");
        System.out.println("Nelly Sofia Martínez González 24420002");
    }
}

