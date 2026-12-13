package mx.unam.dgtic.Proyecto.service.proveedor;

import mx.unam.dgtic.Proyecto.exceptions.ProveedorNotFoundException;
import mx.unam.dgtic.Proyecto.exceptions.TipoMercanciaNotFoundException;
import mx.unam.dgtic.Proyecto.model.contacto.entity.ContactoEntity;
import mx.unam.dgtic.Proyecto.model.proveedor.dto.ProveedorDTO;
import mx.unam.dgtic.Proyecto.model.proveedor.entity.ProveedorEntity;
import mx.unam.dgtic.Proyecto.model.tipomercancia.dto.TipoMercanciaDTO;
import mx.unam.dgtic.Proyecto.model.tipomercancia.entity.TipoMercanciaEntity;
import mx.unam.dgtic.Proyecto.repository.ProveedorRepository;
import mx.unam.dgtic.Proyecto.repository.TipoMercanciaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProveedorServiceImpl implements ProveedorService{
    private ProveedorRepository proveedorRepository;
    private ModelMapper modelMapper;
    private TipoMercanciaRepository tipoMercanciaRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository,ModelMapper modelMapper,TipoMercanciaRepository tipoMercanciaRepository ){
        this.proveedorRepository =proveedorRepository;
        this.modelMapper=modelMapper;
        this.tipoMercanciaRepository=tipoMercanciaRepository;
    }

    private ProveedorDTO modelToDto(ProveedorEntity proveedorEntity){
        ProveedorDTO proveedorDTO=modelMapper.map(proveedorEntity,ProveedorDTO.class);
        proveedorDTO.setNumero(proveedorEntity.getContacto().getNumero());
        proveedorDTO.setCorreo(proveedorEntity.getContacto().getCorreo());
        TipoMercanciaEntity tipoMercancia = tipoMercanciaRepository.findById(proveedorEntity.getTipoMercancia().getIdTipo()).orElseThrow(()-> new TipoMercanciaNotFoundException());
        proveedorDTO.setIdTipo(tipoMercancia.getIdTipo());
        proveedorDTO.setNombreTipo(tipoMercancia.getNombre());
        return proveedorDTO;
    }
    private ProveedorEntity dtoToModel(ProveedorDTO proveedorDTO){
        ProveedorEntity proveedorEntity=modelMapper.map(proveedorDTO,ProveedorEntity.class);
        ContactoEntity contactoEntity=new ContactoEntity();
        contactoEntity.setNumero(proveedorDTO.getNumero());
        contactoEntity.setCorreo(proveedorDTO.getCorreo());
        contactoEntity.setProveedor(proveedorEntity);
        proveedorEntity.setContacto(contactoEntity);
        TipoMercanciaEntity tipoMercancia=new TipoMercanciaEntity();
        tipoMercancia.setIdTipo(proveedorDTO.getIdTipo());
        tipoMercancia.setNombre(proveedorDTO.getNombreTipo());
        proveedorEntity.setTipoMercancia(tipoMercancia);

        return proveedorEntity;
    }

    @Override
    public List<ProveedorDTO> getAllProveedor() {
        return proveedorRepository.findAll()
                .stream()
                .map(this::modelToDto)
                .toList();
    }

    @Override
    public ProveedorDTO getProveedor(Long id) {
        ProveedorEntity proveedorEntity=proveedorRepository.findById(id).orElseThrow(()->new ProveedorNotFoundException());
        return modelToDto(proveedorEntity);
    }

    @Override
    public ProveedorDTO createProveedor(ProveedorDTO proveedorDTO) {
        ProveedorEntity proveedorEntity=dtoToModel(proveedorDTO);
        tipoMercanciaRepository.findById(proveedorEntity.getTipoMercancia().getIdTipo()).orElseThrow(()->new TipoMercanciaNotFoundException());
        proveedorEntity.setId_proveedor(null);


        return modelToDto(proveedorRepository.save(proveedorEntity));
    }

    @Override
    public ProveedorDTO updateProveedor(Long id, ProveedorDTO proveedorDTO) {
        ProveedorEntity proveedorEntity=proveedorRepository.findById(id).orElseThrow(()->new ProveedorNotFoundException());
        proveedorEntity.setNombre(proveedorDTO.getNombre());
        proveedorEntity.setActivo(proveedorDTO.isActivo());
        ContactoEntity contactoEntity=new ContactoEntity();
        contactoEntity.setIdProveedor(proveedorEntity.getId_proveedor());
        contactoEntity.setNumero(proveedorDTO.getNumero());
        contactoEntity.setCorreo(proveedorDTO.getCorreo());
        proveedorEntity.setContacto(contactoEntity);
        TipoMercanciaEntity tipoMercancia=tipoMercanciaRepository.findById(proveedorDTO.getIdTipo()).orElseThrow(()->new TipoMercanciaNotFoundException());
        return modelToDto(proveedorRepository.save(proveedorEntity));
    }

    @Override
    public ProveedorDTO deleteProveedor(Long id) {
        ProveedorEntity proveedorEntity=proveedorRepository.findById(id).orElseThrow(()->new ProveedorNotFoundException());
        proveedorRepository.delete(proveedorEntity);
        return modelToDto(proveedorEntity);

    }
}
