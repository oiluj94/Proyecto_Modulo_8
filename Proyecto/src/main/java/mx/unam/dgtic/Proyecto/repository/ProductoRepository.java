package mx.unam.dgtic.Proyecto.repository;

import mx.unam.dgtic.Proyecto.model.producto.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<ProductoEntity,Long> {
    Optional<ProductoEntity> findByCodigo(String codigo);
    List<ProductoEntity> findByActivoTrueOrderByNombre();
}
