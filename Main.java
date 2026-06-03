package app;

import model.Categoria;
import model.Producto;
import model.Promocion;
import model.Cliente;

public class Main {

    public static void main(String[] args) {

        Categoria cafe =
                new Categoria(1, "Café");

        Producto producto =
                new Producto(
                        1,
                        "Capuccino Premium",
                        8000,
                        "Café con leche espumada",
                        cafe
                );

        Promocion promo =
                new Promocion(
                        1,
                        "Desayuno Perfecto",
                        "Capuccino + Croissant",
                        14500
                );

        Cliente cliente =
                new Cliente(
                        1,
                        "Ana",
                        "ana@email.com",
                        "3000000000"
                );

        System.out.println(producto);
        System.out.println(promo);
        System.out.println(cliente);

    }
}