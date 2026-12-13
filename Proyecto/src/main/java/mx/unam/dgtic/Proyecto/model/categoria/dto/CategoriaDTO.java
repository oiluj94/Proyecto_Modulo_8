package mx.unam.dgtic.Proyecto.model.categoria.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class CategoriaDTO {
    private Long idCategoria;
    private String nombre;
}
