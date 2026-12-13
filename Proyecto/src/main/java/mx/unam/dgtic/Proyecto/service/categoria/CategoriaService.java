package mx.unam.dgtic.Proyecto.service.categoria;

import mx.unam.dgtic.Proyecto.model.categoria.dto.CategoriaDTO;
import mx.unam.dgtic.Proyecto.model.categoria.entity.CategoriaEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoriaService {
    public List<CategoriaDTO> getAllCategoria();
    public CategoriaDTO getCategoria(Long id);
    public CategoriaDTO createCategoria(CategoriaDTO categoriaDTO);
    public CategoriaDTO updateCategoria(Long id,CategoriaDTO categoriaDTO);
    public CategoriaDTO deleteCategoria(Long id);
}
