package mx.unam.dgtic.Proyecto.model.producto.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ProductoDTO {
    private Long idProducto;
    private String nombre;
    private String codigo;
    private Long idCategoria;
    private String categoriaNombre;
    private Integer cantidadExistencia = 0;
    private boolean activo = true;
}
