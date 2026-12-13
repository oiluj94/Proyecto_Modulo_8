package mx.unam.dgtic.Proyecto.controller;

import mx.unam.dgtic.Proyecto.model.categoria.dto.CategoriaDTO;
import mx.unam.dgtic.Proyecto.service.categoria.CategoriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categoria")
public class CategoriaController {
    private CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService){
        this.categoriaService=categoriaService;
    }
    @GetMapping("/")
    public ResponseEntity<List<CategoriaDTO>> getAll(){
        return ResponseEntity.ok(categoriaService.getAllCategoria());
    }
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> getCategoria(@PathVariable Long id){
        return  ResponseEntity.ok(categoriaService.getCategoria(id));
    }
    @PostMapping("/")
    public ResponseEntity<CategoriaDTO> createCategoria(@RequestBody CategoriaDTO categoriaDTO){
        return ResponseEntity.ok(categoriaService.createCategoria(categoriaDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> modificarCategoria(@PathVariable Long id,
                                                           @RequestBody CategoriaDTO categoriaDTO){
        return ResponseEntity.ok(categoriaService.updateCategoria(id, categoriaDTO));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<CategoriaDTO> borrarCategoria(@PathVariable Long id){
        return ResponseEntity.ok(categoriaService.deleteCategoria(id));
    }
}
