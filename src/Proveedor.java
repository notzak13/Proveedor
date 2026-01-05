package negocio;

import java.util.ArrayList;
import java.util.List;

public abstract class Proveedor {
    private String nombre;
    private String pais;
    private List<Contrato> contratos;

    public Proveedor(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
        this.contratos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public List<Contrato> getContratos() {
        return contratos;
    }

    public void agregarContrato(double precio, int duracion) {
        contratos.add(new Contrato(precio, duracion));
    }

    public abstract String getTipoProveedor();

    @Override
    public String toString() {
        return "Nombre: " + nombre + " (" + getTipoProveedor() + "), Pais: " + pais;
    }
}