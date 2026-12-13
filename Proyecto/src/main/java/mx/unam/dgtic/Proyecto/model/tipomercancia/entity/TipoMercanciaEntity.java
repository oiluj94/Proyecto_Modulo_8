package mx.unam.dgtic.Proyecto.model.tipomercancia.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import mx.unam.dgtic.Proyecto.model.proveedor.entity.ProveedorEntity;

import java.util.List;

@Entity
@Table(name = "tipo_mercancia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class TipoMercanciaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo")
    private Long idTipo;

    @NotBlank(message = "el nombre no puede estar vacio")
    @Column(name = "nombre", unique = true)
    private String nombre;

    @OneToMany(mappedBy = "tipoMercancia", fetch = FetchType.LAZY)
    @ToString.Exclude
    @JsonBackReference
    private List<ProveedorEntity> proveedores;

}
