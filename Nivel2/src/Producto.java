import java.util.ArrayList;

public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        setPrecio(precio);
    }
    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("El precio no puede ser negativo.");
            this.precio = 0;
        }
    }
    public void mostrarProducto() {
        System.out.println("Nombre del producto: " + nombre);
        System.out.println("Precio del producto: " + precio);
    }
    public static void main(String[] args) {
        ArrayList<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Sueter", 350));
        productos.add(new Producto("Pantalón", 400));
        productos.add(new Producto("Vestido", 250));

        for (Producto producto : productos) {
            producto.mostrarProducto();
          }
        
    }
}
