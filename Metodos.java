import java.util.Scanner;

public class Metodos {

    Scanner sc = new Scanner(System.in);

    public ObjComidaRapida[][] LLenarRegistros(int n) {
        System.out.println();
        System.out.println("---------------");
        int id = 1;
        ObjComidaRapida[][] ventas = new ObjComidaRapida[n][n];

        for (int i = 0; i < ventas.length; i++) {
            for (int j = 0; j < ventas.length; j++) {
                ObjComidaRapida o = new ObjComidaRapida();
                Metodos m = new Metodos();
                o.setIdPedido(id);
                id++;

                int opt = m.OpcionesMenuComida();

                switch (opt) {
                    case 1:
                        o.setDescripcion("Perro");
                        break;
                    case 2:
                        o.setDescripcion("Salchipapa");
                        break;
                    case 3:
                        o.setDescripcion("Hamburguesa");
                        break;
                    case 4:
                        o.setDescripcion("Perra");
                        break;
                    default:
                        System.out.println("Ingrese una opción válida");
                        break;
                }
                System.out.println("Cantidad: ");
                o.setCantidad(sc.nextInt());
                System.out.println("Precio unitario");
                o.setValor(sc.nextInt());
                o.setTotalPagar(o.getCantidad() * o.getValor());
                o.setEstadoPedido(0);
                ventas[i][j] = o;
            }
        }
        return ventas;
    }

    public void MostrarTurnosPendientes(ObjComidaRapida[][] ventas) {
        for (int i = 0; i < ventas.length; i++) {
            for (int j = 0; j < ventas.length; j++) {
                if (ventas[i][j].getEstadoPedido() == 0) {
                    System.out.println("Turno: " + ventas[i][j].getIdPedido());
                    System.out.println("Producto: " + ventas[i][j].getDescripcion());
                    System.out.println("Cantidad: " + ventas[i][j].getCantidad());
                    System.out.println("Precio unitario: " + ventas[i][j].getValor());
                    System.out.println("Total a pagar: " + ventas[i][j].getTotalPagar());
                    System.out.println("____________________________________________");
                }
                System.out.println();
            }
        }
    }

    public void MostrarTurnosDespachados(ObjComidaRapida[][] ventas) {
        for (int i = 0; i < ventas.length; i++) {
            for (int j = 0; j < ventas.length; j++) {
                if (ventas[i][j].getEstadoPedido() == 1) {
                    System.out.println("Turno: " + ventas[i][j].getIdPedido());
                    System.out.println("Producto: " + ventas[i][j].getDescripcion());
                    System.out.println("Cantidad: " + ventas[i][j].getCantidad());
                    System.out.println("Precio unitario: " + ventas[i][j].getValor());
                    System.out.println("Total a pagar: " + ventas[i][j].getTotalPagar());
                    System.out.println("_________________________________");
                }
                System.out.println();
            }
        }
    }

    public ObjComidaRapida[][] Despachar(ObjComidaRapida[][] ventas) {
        System.out.println("Ingrese el turno a despachar");
        int turno = sc.nextInt();
        for (int i = 0; i < ventas.length; i++) {
            for (int j = 0; j < ventas.length; j++) {
                if (ventas[i][j].getIdPedido() == turno) {
                    ventas[i][j].setEstadoPedido(1);
                }
            }
        }
        return ventas;
    }

    public int OpcionesMenuPrincipal() {
        System.out.println("Bienvenidos a la comida rapida de estructuras de datos.");
        System.out.println("Que desea realizar.");
        System.out.println("1) Ingresar Pedidos.");
        System.out.println("2) Mostrar Pedidos pendientes por despacho.");
        System.out.println("3) Mostrar pedidos despachados.");
        System.out.println("4) Despachar Pedido.");
        System.out.println("5) Salir.");
        return sc.nextInt();
    }

    public int OpcionesMenuComida() {
        System.out.println("seleccione el pedido de su interes");
        System.out.println("1) Perro");
        System.out.println("2) Salchipapa");
        System.out.println("3) Hamburgesa");
        System.out.println("4) Perra");
        return sc.nextInt();
    }

    public int DimensionMatriz() {
        System.out.println("Comidas Rapidas");
        System.out.println("---------------------");
        System.out.print("Dimensión matriz: ");
        return sc.nextInt();
    }

}
