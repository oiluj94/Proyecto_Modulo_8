package mx.unam.dgtic.Proyecto.exceptions;


import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class ManejadorExcepciones {

    // validación de campos (@Valid) -> 400 con el detalle por campo
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarValidacion(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new LinkedHashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errores.put(error.getField(), error.getDefaultMessage());
        }
        Map<String, Object> cuerpo = armarCuerpo(HttpStatus.BAD_REQUEST, "Datos inválidos");
        cuerpo.put("errores", errores);
        return new ResponseEntity<>(cuerpo, HttpStatus.BAD_REQUEST);
    }

    // JSON mal formado o tipo incorrecto en el cuerpo -> 400
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> manejarJsonInvalido(HttpMessageNotReadableException ex) {
        return new ResponseEntity<>(
                armarCuerpo(HttpStatus.BAD_REQUEST, "El cuerpo de la petición no es un JSON válido"),
                HttpStatus.BAD_REQUEST);
    }

    // id con formato incorrecto en la URL (por ejemplo /api/proveedor/abc) -> 400
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Map<String, Object>> manejarTipoIncorrecto(MethodArgumentTypeMismatchException ex) {
        return new ResponseEntity<>(
                armarCuerpo(HttpStatus.BAD_REQUEST, "El valor de '" + ex.getName() + "' no es válido"),
                HttpStatus.BAD_REQUEST);
    }

    // no encontrado -> 404
    @ExceptionHandler({ProveedorNotFoundException.class, TipoMercanciaNotFoundException.class,
            ProductoNotFoundException.class})
    public ResponseEntity<Map<String, Object>> manejarNoEncontrado(RuntimeException ex) {
        String mensaje = ex.getMessage() != null ? ex.getMessage() : "Recurso no encontrado";
        return new ResponseEntity<>(armarCuerpo(HttpStatus.NOT_FOUND, mensaje), HttpStatus.NOT_FOUND);
    }

    // duplicados -> 409
    /*
    @ExceptionHandler(ProveedorDuplicadoException.class)
    public ResponseEntity<Map<String, Object>> manejarDuplicado(ProveedorDuplicadoException ex) {
        return new ResponseEntity<>(armarCuerpo(HttpStatus.CONFLICT, ex.getMessage()), HttpStatus.CONFLICT);
    }
    */

    // respaldo por si la base rechaza algo que no validamos -> 409
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> manejarIntegridad(DataIntegrityViolationException ex) {
        return new ResponseEntity<>(
                armarCuerpo(HttpStatus.CONFLICT, "La operación viola una restricción de la base de datos"),
                HttpStatus.CONFLICT);
    }

    // cualquier otro error -> 500 sin exponer detalles internos
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> manejarGeneral(Exception ex) {
        return new ResponseEntity<>(
                armarCuerpo(HttpStatus.INTERNAL_SERVER_ERROR, "Error interno del servidor"),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private Map<String, Object> armarCuerpo(HttpStatus estado, String mensaje) {
        Map<String, Object> cuerpo = new LinkedHashMap<>();
        cuerpo.put("fecha", LocalDateTime.now().toString());
        cuerpo.put("estado", estado.value());
        cuerpo.put("error", estado.getReasonPhrase());
        cuerpo.put("mensaje", mensaje);
        return cuerpo;
    }
}
