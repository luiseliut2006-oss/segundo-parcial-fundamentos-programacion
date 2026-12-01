import java.util.Scanner;

public class Problema2 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String[] opciones = {"Productos", "Punto de Venta", "Inventario", "Ventas", "Salida"};
        int op;
        do {
            MostrarMenu(opciones);
            op = leerOpcion(opciones.length);
            ejecutar(op);
        } while (op != 5);
        sc.close();
    }

    static void MostrarMenu(String opciones[]) {
        System.out.println("\n====================================");
        System.out.println("TIENDA DE ABARROTES LA PEQUEÑA");
        System.out.println("====================================\n");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
    }

    static int leerOpcion(int max) {
        while (true) {
            System.out.print("Seleccione una opcion: ");
            String txt = sc.nextLine().trim();
            if (txt.isEmpty()) {
                System.out.println("No puede estar vacio");
                continue;
            }
            try {
                int n = Integer.parseInt(txt);
                if (n >= 1 && n <= max) return n;
                System.out.println("Opcion fuera de rango (1-" + max + ")");
            } catch (NumberFormatException e) {
                System.out.println("Debe ser un numero");
            }
        }
    }

    static void ejecutar(int op) {
        switch (op) {
            case 1: System.out.println("Menu Productos"); break;
            case 2: System.out.println("Menu Punto de Venta"); break;
            case 3: System.out.println("Menu Inventario"); break;
            case 4: System.out.println("Menu Ventas"); break;
            case 5: System.out.println("Salida del Sistema"); break;
        }
    }
}
