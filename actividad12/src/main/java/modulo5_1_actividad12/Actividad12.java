package modulo5_1_actividad12;

public class Actividad12 {
    public static void main(String[] args) {
        int quantity = 2;
        double price = 3.5;
        String itemName = "cuaderno";
        boolean outOfStock = false;
        // TODO: muestra el estado del carrito.
        if (outOfStock == false) {
            System.out.println(quantity + " " + itemName + (quantity > 1 ? "s" : ""));
            System.out.println("Total: " + price * quantity);
        }
    }
}
