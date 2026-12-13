package mx.unam.dgtic.Proyecto.model.proveedor.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import mx.unam.dgtic.Proyecto.model.contacto.entity.ContactoEntity;
import mx.unam.dgtic.Proyecto.model.tipomercancia.entity.TipoMercanciaEntity;

import java.util.List;

@Entity
@Table(name = "proveedor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ProveedorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proveedor")
    private Long id_proveedor;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(unique = true)
    private String nombre;

    @Column
    private boolean activo;

    @OneToOne(mappedBy = "proveedor", cascade = CascadeType.ALL)
    private ContactoEntity contacto;

    @ManyToOne
    @JoinColumn(name = "id_tipo")
    private TipoMercanciaEntity tipoMercancia;




}
