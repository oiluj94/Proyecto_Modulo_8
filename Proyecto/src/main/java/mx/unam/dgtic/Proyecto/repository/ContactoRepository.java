package mx.unam.dgtic.Proyecto.repository;

import mx.unam.dgtic.Proyecto.model.contacto.entity.ContactoEntity;
import mx.unam.dgtic.Proyecto.model.producto.entity.ProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactoRepository extends JpaRepository<ContactoEntity,Long> {
}
