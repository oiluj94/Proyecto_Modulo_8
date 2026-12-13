package mx.unam.dgtic.Proyecto.controller;

import jakarta.validation.Valid;
import mx.unam.dgtic.Proyecto.model.proveedor.dto.ProveedorDTO;
import mx.unam.dgtic.Proyecto.service.proveedor.ProveedorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proveedor")
public class ProveedorController {
    private ProveedorService proveedorService;

    public ProveedorController(ProveedorService proveedorService){
        this.proveedorService=proveedorService;
    }
    @GetMapping("/")
    public ResponseEntity<List<ProveedorDTO>> getAllProveedor(){
        return ResponseEntity.ok(proveedorService.getAllProveedor());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProveedorDTO> getProveedor(@PathVariable Long id){
        return ResponseEntity.ok(proveedorService.getProveedor(id));
    }
    @PostMapping("/")
    public ResponseEntity<ProveedorDTO> createProveedor(@Valid @RequestBody ProveedorDTO proveedorDTO){
        return ResponseEntity.ok(proveedorService.createProveedor(proveedorDTO));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProveedorDTO> updateProveedor(@PathVariable Long id,
                                                        @Valid@RequestBody ProveedorDTO proveedorDTO){
        return ResponseEntity.ok(proveedorService.updateProveedor(id,proveedorDTO));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ProveedorDTO> DeleteProveedor(@PathVariable Long id){
        return ResponseEntity.ok(proveedorService.deleteProveedor(id));
    }
}
