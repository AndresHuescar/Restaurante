public class Entrada extends Plato {

    public Entrada(String nombre, double precioBase) throws PrecioInvalidoException {
        super(nombre, precioBase);
    }

    @Override
    public double calcularPrecio() {
        return getPrecioBase();
    }
}


