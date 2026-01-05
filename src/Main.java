package vista;

import util.SistemaNegocio;
import negocio.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaNegocio sistema = new SistemaNegocio();
        int opc;

        do {
            sistema.menu();
            opc = sc.nextInt();
            sc.nextLine(); // Limpieza de buffer estilo taller

            switch (opc) {
                case 1:
                    System.out.print("Tipo (1.Cloud, 2.SaaS, 3.Pago): ");
                    int t = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("Pais: ");
                    String p = sc.nextLine();
                    sistema.agregarProveedor(t, n, p);
                    break;

                case 2:
                    System.out.print("Nombre Cliente: ");
                    sistema.agregarCliente(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Nombre Cliente: ");
                    ClienteEmpresa c = sistema.buscarCliente(sc.nextLine());
                    System.out.print("Nombre Proveedor: ");
                    Proveedor prov = sistema.buscarProveedor(sc.nextLine());

                    if (c != null && prov != null) {
                        System.out.print("Precio Contrato: ");
                        double pre = sc.nextDouble();
                        System.out.print("Meses: ");
                        int mes = sc.nextInt();
                        sc.nextLine();
                        prov.agregarContrato(pre, mes);
                        c.contratarProveedor(prov);
                        System.out.println("Contrato creado exitosamente.");
                    } else {
                        System.out.println("Error: Cliente o Proveedor no encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Cliente: ");
                    ClienteEmpresa c2 = sistema.buscarCliente(sc.nextLine());
                    System.out.print("Tipo a verificar (Cloud/SaaS/Pago): ");
                    String tipo = sc.nextLine();

                    if (c2 != null) {
                        if (c2.tieneTipoProveedor(tipo))
                            System.out.println("El cliente SI posee este tipo de proveedor.");
                        else
                            System.out.println("El cliente NO posee este tipo de proveedor.");
                    } else {
                        System.out.println("Cliente no existe.");
                    }
                    break;

                case 5:
                    System.out.print("Nombre del Cliente para ver contratos: ");
                    ClienteEmpresa c3 = sistema.buscarCliente(sc.nextLine());
                    if (c3 != null) {
                        System.out.println("=== CONTRATOS ACTIVOS ===");
                        System.out.println(c3.listarContratosActivos());
                    } else {
                        System.out.println("Cliente no encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opc != 6);

        sc.close();
    }
}