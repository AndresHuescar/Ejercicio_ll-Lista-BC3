import java.util.ArrayList;
import java.util.Scanner;

public class listas {
    public static void main(String[] args) {

        // Creo un ArrayList para guardar las tareas
        ArrayList<String> tareas = new ArrayList<>();

        // Creo el Scanner para poder leer lo que escriba el usuario
        Scanner sc = new Scanner(System.in);

        // Declaro la variable donde guardaré la opción del menú
        int opcion;

        // Repito el menú hasta que el usuario elija salir (0)
        do {
            System.out.println("\n____MENU TAREAS____");
            System.out.println("1. Añadir tarea");
            System.out.println("2. Insertar tarea en posición");
            System.out.println("3. Eliminar tarea por posición");
            System.out.println("4. Mostrar tareas");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            // Leo la opción elegida
            opcion = sc.nextInt();
            sc.nextLine(); // Limpio el buffer después de leer el número

            // Uso un switch para ejecutar la opción seleccionada
            switch (opcion) {

                case 1:
                    // Pido una tarea y la añado al final de la lista
                    System.out.print("Introduce la tarea: ");
                    tareas.add(sc.nextLine());
                    break;

                case 2:
                    // Pido la posición donde quiero insertar la tarea
                    System.out.print("Posición: ");
                    int pos = sc.nextInt();
                    sc.nextLine();

                    // Compruebo que la posición no sea negativa
                    if (pos >= 0) {

                        // Compruebo que la posición esté dentro del tamaño permitido
                        if (pos <= tareas.size()) {

                            // Inserto la nueva tarea en la posición indicada
                            System.out.print("Introduce la tarea: ");
                            tareas.add(pos, sc.nextLine());

                        } else {
                            System.out.println("Posición fuera de rango");
                        }
                    }
                    break;

                case 3:
                    // Pido la posición de la tarea que quiero eliminar
                    System.out.print("Posición que se elimina: ");
                    int eliminar = sc.nextInt();

                    // Compruebo que la posición no sea negativa
                    if (eliminar >= 0) {

                        // Compruebo que la posición exista en la lista
                        if (eliminar < tareas.size()) {

                            // Elimino la tarea de esa posición
                            tareas.remove(eliminar);

                        } else {
                            System.out.println("Posición fuera de rango");
                        }
                    }
                    break;

                case 4:
                    // Recorro la lista y muestro cada tarea con su índice
                    for (int i = 0; i < tareas.size(); i++) {
                        System.out.println(i + ". " + tareas.get(i));
                    }
                    break;
            }

        } while (opcion != 0); // El programa termina cuando el usuario introduce 0
    }
}
