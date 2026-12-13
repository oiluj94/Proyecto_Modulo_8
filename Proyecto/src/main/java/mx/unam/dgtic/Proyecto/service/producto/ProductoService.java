package mx.unam.dgtic.Proyecto.service.producto;

import mx.unam.dgtic.Proyecto.model.producto.dto.ProductoDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductoService {
    public List<ProductoDTO> getAllProductos();
    public ProductoDTO getProducto(Long id);
    public ProductoDTO createProducto(ProductoDTO productoDTO);
    public ProductoDTO updateProducto(Long id, ProductoDTO productoDTO);
    public ProductoDTO deleteProducto(Long id);

}
