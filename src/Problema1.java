import java.util.Scanner;

public class Problema1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] prod = new String[10][4];

        for (int i = 0; i < 10; i++) {
            System.out.println("Producto " + (i + 1));
            System.out.print("Codigo: ");
            prod[i][0] = sc.nextLine();
            System.out.print("Nombre: ");
            prod[i][1] = sc.nextLine();
            System.out.print("Precio: ");
            prod[i][2] = sc.nextLine();
            System.out.print("Cantidad: ");
            prod[i][3] = sc.nextLine();
        }

        int total = 0, agotados = 0;
        int mayor = Integer.parseInt(prod[0][3].trim());
        String codMayor = prod[0][0];

        for (int i = 0; i < 10; i++) {
            int cant = Integer.parseInt(prod[i][3].trim());
            total += cant;
            if (cant == 0) agotados++;
            if (cant > mayor) {
                mayor = cant;
                codMayor = prod[i][0];
            }
        }

        System.out.println();
        System.out.println("Stock Total = " + total);
        System.out.println("Productos Agotados = " + agotados);
        System.out.println("Mayor Stock = " + mayor);
        System.out.println("Codigo Mayor Stock = " + codMayor);
        sc.close();
    }
}
