package mx.unam.dgtic.Proyecto.model.categoria.entity;



import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import mx.unam.dgtic.Proyecto.model.producto.entity.ProductoEntity;

import java.util.List;

@Entity
@Table(name = "categoria")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class CategoriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Long idCategoria;

    @NotBlank(message = "el nombre no puede estar vacio")
    @Column(name = "nombre", unique = true)
    private String nombre;

    @OneToMany(mappedBy = "categoria", fetch = FetchType.LAZY)
    @ToString.Exclude
    @JsonBackReference
    private List<ProductoEntity> productos;

    public CategoriaEntity(Long idCategoria,String nombre){
        this.idCategoria=idCategoria;
        this.nombre=nombre;
    }
}