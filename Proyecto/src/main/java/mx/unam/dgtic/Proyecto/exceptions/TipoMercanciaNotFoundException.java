package mx.unam.dgtic.Proyecto.exceptions;

public class TipoMercanciaNotFoundException extends RuntimeException {
    public TipoMercanciaNotFoundException(){super("Tipo Mercancia no existe.");}
    public TipoMercanciaNotFoundException(String message) {
        super(message);
    }
}
