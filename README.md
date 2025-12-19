GESTIÓN DE RESTAURANTE
Desarrolla un programa en Java para un restaurante que permita gestionar distintos tipos de 
platos del menú mediante una estructura jerárquica. 
El sistema debe incluir una clase abstracta llamada Plato, que represente un plato genérico y 
contenga atributos encapsulados como el nombre y el precio base, los cuales deben validarse 
mediante una excepción personalizada que se lance cuando el precio sea incorrecto. Esta clase 
abstracta debe declarar el método abstracto calcularPrecio(), que será implementado de 
manera distinta por cada tipo de plato. 
A partir de ella, se deben definir tres clases hijas: Entrada, PlatoFuerte y Postre, las cuales 
implementarán el cálculo del precio aplicando polimorfismo. PlatoFuerte debe añadir un 
recargo sobre el precio base, mientras que Postre debe incluir una sobrecarga de métodos que 
permita calcular el precio aplicando un descuento opcional. 
Además, el programa debe incluir una clase Pedido que gestione un conjunto de platos 
utilizando un array de tamaño fijo, permitiendo agregar platos mientras se controla la 
aparición de errores cuando el array esté lleno. Esta clase también debe ofrecer métodos 
sobrecargados para calcular el total del pedido tanto con propina como sin ella. 
Finalmente, se debe crear una clase principal que demuestre el funcionamiento del sistema 
creando varios platos, agregándolos al pedido, aplicando polimorfismo al calcular los precios, 
utilizando correctamente la sobrecarga de métodos y manejando las excepciones generadas 
por precios inválidos o por superar la capacidad del array.
