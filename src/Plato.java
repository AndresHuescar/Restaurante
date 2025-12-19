public abstract class Plato {
    public int length;
    private String nombre;
    private double precioBase;

    public Plato(String nombre, double precioBase) throws PrecioInvalidoException {
        if (precioBase <= 0) {
            throw new PrecioInvalidoException("El precio debe ser mayor que 0");
        }
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public abstract double calcularPrecio();

    @Override
    public String toString() {
        return nombre + " - " + precioBase + "€";
    }
}


