public class Main {
    public static void main(String[] args) throws Exception {
        Pedido pedido = new Pedido(3);

        Entrada entrada = new Entrada("Entrada", 20);
        PlatoFuerte platoFuerte = new PlatoFuerte("Plato Fuerte", 25,4);
        Postre postre = new Postre("Postre", 15);

        pedido.agregarPlato(entrada);
        pedido.agregarPlato(platoFuerte);
        pedido.agregarPlato(postre);

        System.out.println("Total sin propina: " + pedido.calcularTotal());
        System.out.println("Total con propina: " + pedido.calcularTotal(5));
    }
}