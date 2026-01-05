package util;

import negocio.*;
import java.util.ArrayList;
import java.util.List;

public class SistemaNegocio {
    private List<Proveedor> proveedores;
    private List<ClienteEmpresa> clientes;

    public SistemaNegocio() {
        proveedores = new ArrayList<>();
        clientes = new ArrayList<>();
    }

    public void agregarProveedor(int tipo, String nom, String pais) {
        if (tipo == 1) proveedores.add(new ProveedorCloud(nom, pais));
        else if (tipo == 2) proveedores.add(new ProveedorSaaS(nom, pais));
        else proveedores.add(new ProveedorPasarelasPago(nom, pais));
    }

    public void agregarCliente(String nom) {
        clientes.add(new ClienteEmpresa(nom));
    }

    public Proveedor buscarProveedor(String nom) {
        for (Proveedor p : proveedores) {
            if (p.getNombre().equalsIgnoreCase(nom)) return p;
        }
        return null;
    }

    public ClienteEmpresa buscarCliente(String nom) {
        for (ClienteEmpresa c : clientes) {
            if (c.getNombre().equalsIgnoreCase(nom)) return c;
        }
        return null;
    }

    public void menu() {
        System.out.println("\n--- GESTOR PROVEEDORES DIGITALES ---");
        System.out.println("1. Registrar Proveedor");
        System.out.println("2. Registrar Cliente");
        System.out.println("3. Contratar y Crear Contrato");
        System.out.println("4. Verificar Tipo por Cliente");
        System.out.println("5. Listar Contratos Activos");
        System.out.println("6. Salir");
        System.out.print("Seleccione: ");
    }
}