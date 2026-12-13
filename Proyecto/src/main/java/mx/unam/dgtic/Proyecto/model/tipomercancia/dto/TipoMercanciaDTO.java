package mx.unam.dgtic.Proyecto.model.tipomercancia.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Getter
@Setter
@Builder
public class TipoMercanciaDTO {
    private Long idTipo;
    private String nombre;
}
