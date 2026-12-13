package mx.unam.dgtic.Proyecto.service.tipomercancia;

import mx.unam.dgtic.Proyecto.exceptions.TipoMercanciaNotFoundException;
import mx.unam.dgtic.Proyecto.model.categoria.dto.CategoriaDTO;
import mx.unam.dgtic.Proyecto.model.categoria.entity.CategoriaEntity;
import mx.unam.dgtic.Proyecto.model.tipomercancia.dto.TipoMercanciaDTO;
import mx.unam.dgtic.Proyecto.model.tipomercancia.entity.TipoMercanciaEntity;
import mx.unam.dgtic.Proyecto.repository.TipoMercanciaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoMercanciaServiceImpl implements TipoMercanciaService{

    private TipoMercanciaRepository tipoMercanciaRepository;
    private ModelMapper modelMapper;

    TipoMercanciaServiceImpl(TipoMercanciaRepository tipoMercanciaRepository,ModelMapper modelMapper){
        this.tipoMercanciaRepository=tipoMercanciaRepository;
        this.modelMapper=modelMapper;
    }

    private TipoMercanciaDTO modelToDto(TipoMercanciaEntity tipoMercanciaEntity){
        TipoMercanciaDTO tipoMercanciaDTO=modelMapper.map(tipoMercanciaEntity,TipoMercanciaDTO.class);
        return tipoMercanciaDTO;
    }
    private TipoMercanciaEntity dtoToModel(TipoMercanciaDTO tipoMercanciaDTO){
        TipoMercanciaEntity tipoMercanciaEntity=modelMapper.map(tipoMercanciaDTO,TipoMercanciaEntity.class);
        return tipoMercanciaEntity;
    }


    @Override
    public List<TipoMercanciaDTO> getAllTipoMercancia() {
        return tipoMercanciaRepository.findAll()
                .stream()
                .map(this::modelToDto)
                .toList();
    }

    @Override
    public TipoMercanciaDTO getTipoMercancia(Long id) {
        TipoMercanciaDTO tipoMercanciaDTO=modelToDto(tipoMercanciaRepository.findById(id).orElseThrow(()->new TipoMercanciaNotFoundException()));
        return tipoMercanciaDTO;

    }

    @Override
    public TipoMercanciaDTO createTipoMercancia(TipoMercanciaDTO tipoMercanciaDTO) {
        TipoMercanciaEntity tipoMercanciaEntity=dtoToModel(tipoMercanciaDTO);
        tipoMercanciaEntity.setIdTipo(null);
        return modelToDto(tipoMercanciaRepository.save(tipoMercanciaEntity));
    }

    @Override
    public TipoMercanciaDTO updateTipoMercancia(Long id, TipoMercanciaDTO tipoMercanciaDTO) {
        TipoMercanciaEntity tipoMercanciaEntity=tipoMercanciaRepository.findById(id).orElseThrow(()->new TipoMercanciaNotFoundException());
        tipoMercanciaEntity.setNombre(tipoMercanciaDTO.getNombre());
        return modelToDto(tipoMercanciaRepository.save(tipoMercanciaEntity));
    }

    @Override
    public TipoMercanciaDTO deleteTipoMercancia(Long id) {
        TipoMercanciaEntity tipoMercanciaEntity=tipoMercanciaRepository.findById(id).orElseThrow(()->new TipoMercanciaNotFoundException());
        tipoMercanciaRepository.delete(tipoMercanciaEntity);
        return modelToDto(tipoMercanciaEntity);
    }
}
