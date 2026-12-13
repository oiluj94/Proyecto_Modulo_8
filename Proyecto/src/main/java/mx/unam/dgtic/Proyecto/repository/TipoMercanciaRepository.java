package mx.unam.dgtic.Proyecto.repository;


import mx.unam.dgtic.Proyecto.model.tipomercancia.entity.TipoMercanciaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoMercanciaRepository extends JpaRepository<TipoMercanciaEntity,Long> {
}
