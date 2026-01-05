package negocio;

import java.util.ArrayList;
import java.util.List;

public class ClienteEmpresa {
    private String nombre;
    private List<Proveedor> proveedores;

    public ClienteEmpresa(String nombre) {
        this.nombre = nombre;
        this.proveedores = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void contratarProveedor(Proveedor p) {
        proveedores.add(p);
    }

    public boolean tieneTipoProveedor(String tipo) {
        for (Proveedor p : proveedores) {
            if (p.getTipoProveedor().equalsIgnoreCase(tipo))
                return true;
        }
        return false;
    }

    public String listarContratosActivos() {
        StringBuilder sb = new StringBuilder();
        for (Proveedor p : proveedores) {
            for (Contrato c : p.getContratos()) {
                if (c.estaActivo())
                    sb.append("Proveedor: ").append(p.getNombre()).append(" - ").append(c).append("\n");
            }
        }
        return sb.toString();
    }
}