package mx.unam.dgtic.Proyecto.controller;

import mx.unam.dgtic.Proyecto.model.producto.dto.ProductoDTO;
import mx.unam.dgtic.Proyecto.repository.ProductoRepository;
import mx.unam.dgtic.Proyecto.service.producto.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/producto")
public class ProductoController {
    private ProductoService productoService;

    public ProductoController(ProductoService productoService){
        this.productoService=productoService;
    }

    @GetMapping("/")
    public ResponseEntity<List<ProductoDTO>> getAllProducto(){
        return ResponseEntity.ok(productoService.getAllProductos());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> getProducto(@PathVariable Long id){
        return ResponseEntity.ok(productoService.getProducto(id));
    }
    @PostMapping("/")
    public ResponseEntity<ProductoDTO> createProducto(@RequestBody ProductoDTO productoDTO){
        return ResponseEntity.ok(productoService.createProducto(productoDTO));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> updateProducto(@PathVariable Long id,
                                                      @RequestBody ProductoDTO productoDTO){
        return ResponseEntity.ok(productoService.updateProducto(id, productoDTO));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ProductoDTO> deleteProducto(@PathVariable Long id){
        return ResponseEntity.ok(productoService.deleteProducto(id));
    }
}
