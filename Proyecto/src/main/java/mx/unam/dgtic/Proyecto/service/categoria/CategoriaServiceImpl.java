package mx.unam.dgtic.Proyecto.service.categoria;

import mx.unam.dgtic.Proyecto.exceptions.CategoriaNotFoundException;
import mx.unam.dgtic.Proyecto.model.categoria.dto.CategoriaDTO;
import mx.unam.dgtic.Proyecto.model.categoria.entity.CategoriaEntity;
import mx.unam.dgtic.Proyecto.repository.CategoriaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService{

    private CategoriaRepository categoriaRepository;
    private ModelMapper modelMapper;


    public CategoriaServiceImpl(CategoriaRepository categoriaRepository, ModelMapper modelMapper){
        this.categoriaRepository=categoriaRepository;
        this.modelMapper=modelMapper;
    }

    private CategoriaDTO modelToDto(CategoriaEntity categoriaEntity){
        CategoriaDTO categoriaDTO=modelMapper.map(categoriaEntity,CategoriaDTO.class);
        return categoriaDTO;
    }
    private CategoriaEntity dtoToModel(CategoriaDTO categoriaDTO){
        CategoriaEntity categoriaEntity=modelMapper.map(categoriaDTO,CategoriaEntity.class);
        return categoriaEntity;
    }

    @Override
    public List<CategoriaDTO> getAllCategoria() {
        return categoriaRepository.findAll()
                .stream()
                .map(this::modelToDto)
                .toList();
    }

    @Override
    public CategoriaDTO getCategoria(Long id) {
        return modelToDto(categoriaRepository.findById(id).orElseThrow(()->new CategoriaNotFoundException()));
    }

    @Override
    public CategoriaDTO createCategoria(CategoriaDTO categoriaDTO) {
        CategoriaEntity categoriaEntity=dtoToModel(categoriaDTO);
        categoriaEntity.setIdCategoria(null);
        categoriaRepository.save(categoriaEntity);
        return modelToDto(categoriaEntity);
    }

    @Override
    public CategoriaDTO updateCategoria(Long id,CategoriaDTO categoriaDTO) {
        CategoriaEntity categoriaEntity=categoriaRepository.findById(id).orElseThrow(()->new CategoriaNotFoundException());
        categoriaEntity.setNombre(categoriaDTO.getNombre());
        return modelToDto(categoriaRepository.save(categoriaEntity));
    }

    @Override
    public CategoriaDTO deleteCategoria(Long id) {
        CategoriaEntity categoriaEntity=categoriaRepository.findById(id).orElseThrow(()->new CategoriaNotFoundException());
        categoriaRepository.delete(categoriaEntity);
        return modelToDto(categoriaEntity);
    }
}
