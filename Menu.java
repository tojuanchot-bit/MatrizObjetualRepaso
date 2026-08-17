import java.util.Scanner;

import javax.swing.JOptionPane;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Metodos m = new Metodos();
        boolean continuar = true;
        int n = m.DimensionMatriz();
        ObjComidaRapida[][] ventas = new ObjComidaRapida[1][1];

        while (continuar) {
            int opt = m.OpcionesMenuPrincipal();
            switch (opt) {
                case 1:
                    ventas = m.LLenarRegistros(n);
                    break;

                case 2:
                    System.out.println("Turnos Pendientes: ");
                    m.MostrarTurnosPendientes(ventas);
                    break;
                case 3:
                    System.out.println("Despachados: ");
                    m.MostrarTurnosDespachados(ventas);
                    break;
                case 4:
                    ventas = m.Despachar(ventas);
                    break;
                case 5:
                    System.out.println("Feliz dia");
                    continuar = false;
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Ingrese una opción válida.");
                    break;
            }

        }

    }

}
