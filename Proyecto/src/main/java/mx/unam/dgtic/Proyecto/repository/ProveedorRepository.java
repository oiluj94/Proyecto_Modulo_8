package mx.unam.dgtic.Proyecto.repository;


import mx.unam.dgtic.Proyecto.model.proveedor.entity.ProveedorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProveedorRepository extends JpaRepository<ProveedorEntity,Long> {
    public Optional<ProveedorEntity> findByNombre(String nombre);
    List<ProveedorEntity> findByActivoTrueOrderByNombre();
}
