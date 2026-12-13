package mx.unam.dgtic.Proyecto.exceptions;

public class CategoriaNotFoundException extends RuntimeException {
    public CategoriaNotFoundException(){super("Categoria No existe.");}
    public CategoriaNotFoundException(String message) {
        super(message);
    }
}
