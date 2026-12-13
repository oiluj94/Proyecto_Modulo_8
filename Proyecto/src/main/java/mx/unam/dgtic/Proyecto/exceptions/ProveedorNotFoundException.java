package mx.unam.dgtic.Proyecto.exceptions;

public class ProveedorNotFoundException extends RuntimeException {
    public ProveedorNotFoundException(){super("Proveedor no existe");}
    public ProveedorNotFoundException(String message) {
        super(message);
    }
}
