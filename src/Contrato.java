package negocio;

public class Contrato {
    private double precio;
    private int duracionMeses;

    public Contrato(double precio, int duracionMeses) {
        this.precio = precio;
        this.duracionMeses = duracionMeses;
    }

    public double getPrecio() {
        return precio;
    }

    public int getDuracionMeses() {
        return duracionMeses;
    }

    public boolean estaActivo() {
        if (duracionMeses > 0)
            return true;
        return false;
    }

    @Override
    public String toString() {
        return "Precio: " + precio + ", Duracion: " + duracionMeses + " meses";
    }
}