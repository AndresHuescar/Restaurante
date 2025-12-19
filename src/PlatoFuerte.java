public class PlatoFuerte extends Plato {

    private double recargo;

    public PlatoFuerte(String nombre, double precioBase, double recargo)
            throws PrecioInvalidoException {
        super(nombre, precioBase);
        this.recargo = recargo;
    }

    @Override
    public double calcularPrecio() {
        return getPrecioBase() + recargo;
    }
}

