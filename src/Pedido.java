public class Pedido {
    private Plato[] platos;
    private int contador;

    public Pedido(int capacidad) {
        platos = new Plato[capacidad];
        contador = 0;
    }

    public void agregarPlato(Plato p) throws Exception {
        if (contador >= platos.length) {
            throw new Exception("El pedido está lleno.");
        }
        platos[contador] = p;
        contador++;
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < contador; i++) {
            total += platos[i].calcularPrecio();
        }
        return total;
    }

    // Sobrecarga: total con propina
    public double calcularTotal(double propinaPorcentaje) {
        double total = calcularTotal();
        return total + (total * propinaPorcentaje / 100);
    }
}
