package mx.unam.dgtic.Proyecto.exceptions;

public class ProductoNotFoundException extends RuntimeException {
    public ProductoNotFoundException(){super("Producto no existe");}
    public ProductoNotFoundException(String message) {
        super(message);
    }
}
