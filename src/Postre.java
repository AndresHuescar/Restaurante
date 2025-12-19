public class Postre extends Plato {
    private double descuento;

    public Postre(String nombre, double precioBase) throws PrecioInvalidoException {
        super(nombre, precioBase);
        this.descuento = descuento;
    }

    public Postre(double precioBase, String nombre) throws PrecioInvalidoException {
        super(nombre, precioBase);
        this.descuento = 0;
    }

    @Override
    public double calcularPrecio() {
        if (descuento > 0) {
        return getPrecioBase() - getPrecioBase() * descuento / 100;
        } else {
            return getPrecioBase();
        }
    }
}






