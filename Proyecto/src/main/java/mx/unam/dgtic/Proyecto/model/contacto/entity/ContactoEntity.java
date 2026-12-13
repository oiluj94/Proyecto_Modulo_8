package mx.unam.dgtic.Proyecto.model.contacto.entity;



import jakarta.persistence.*;
import lombok.*;
import mx.unam.dgtic.Proyecto.model.proveedor.entity.ProveedorEntity;

@Entity
@Table(name = "contacto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ContactoEntity {

    @Id
    @Column(name = "id_proveedor")
    private Long idProveedor;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_proveedor")
    @ToString.Exclude
    private ProveedorEntity proveedor;

    @Column
    private String numero;

    @Column
    private String correo;

}
