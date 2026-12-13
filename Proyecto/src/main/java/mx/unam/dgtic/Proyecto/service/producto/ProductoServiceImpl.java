package mx.unam.dgtic.Proyecto.service.producto;

import mx.unam.dgtic.Proyecto.exceptions.ProductoNotFoundException;
import mx.unam.dgtic.Proyecto.model.categoria.entity.CategoriaEntity;
import mx.unam.dgtic.Proyecto.model.producto.dto.ProductoDTO;
import mx.unam.dgtic.Proyecto.model.producto.entity.ProductoEntity;
import mx.unam.dgtic.Proyecto.model.tipomercancia.dto.TipoMercanciaDTO;
import mx.unam.dgtic.Proyecto.model.tipomercancia.entity.TipoMercanciaEntity;
import mx.unam.dgtic.Proyecto.repository.ProductoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService{
    private ProductoRepository productoRepository;
    private ModelMapper modelMapper;

    public ProductoServiceImpl(ProductoRepository productoRepository,ModelMapper modelMapper){
        this.productoRepository=productoRepository;
        this.modelMapper=modelMapper;
    }

    private ProductoDTO productoDTO(ProductoEntity productoEntity){
        ProductoDTO productoDTO=modelMapper.map(productoEntity,ProductoDTO.class);
        return productoDTO;
    }
    private ProductoEntity dtoToModel(ProductoDTO productoDTO){
        ProductoEntity productoEntity=modelMapper.map(productoDTO,ProductoEntity.class);
        return productoEntity;
    }

    @Override
    public List<ProductoDTO> getAllProductos() {
        return productoRepository.findAll()
                .stream()
                .map(this::productoDTO)
                .toList();
    }

    @Override
    public ProductoDTO getProducto(Long id) {
        ProductoEntity productoEntity=productoRepository.findById(id).orElseThrow(()->new ProductoNotFoundException());
        return productoDTO(productoEntity);
    }

    @Override
    public ProductoDTO createProducto(ProductoDTO productoDTO) {
        ProductoEntity productoEntity=dtoToModel(productoDTO);
        productoEntity.setIdProducto(null);
        return productoDTO(productoRepository.save(productoEntity));
    }

    @Override
    public ProductoDTO updateProducto(Long id, ProductoDTO productoDTO) {
        ProductoEntity productoEntity=productoRepository.findById(id).orElseThrow(()->new ProductoNotFoundException());
        productoEntity.setActivo(productoDTO.isActivo());
        productoEntity.setNombre(productoDTO.getNombre());
        productoEntity.setCodigo(productoDTO.getCodigo());
        productoEntity.setCategoria(new CategoriaEntity(productoDTO.getIdCategoria(),productoDTO.getCategoriaNombre()));
        productoEntity.setCantidadExistencia(productoDTO.getCantidadExistencia());

        return productoDTO(productoRepository.save(productoEntity));
    }

    @Override
    public ProductoDTO deleteProducto(Long id) {
        ProductoEntity productoEntity=productoRepository.findById(id).orElseThrow(()->new ProductoNotFoundException());
        productoRepository.delete(productoEntity);
        return productoDTO(productoEntity);
    }
}
