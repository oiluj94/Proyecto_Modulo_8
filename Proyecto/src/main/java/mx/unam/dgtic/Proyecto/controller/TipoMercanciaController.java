package mx.unam.dgtic.Proyecto.controller;

import mx.unam.dgtic.Proyecto.model.tipomercancia.dto.TipoMercanciaDTO;
import mx.unam.dgtic.Proyecto.service.tipomercancia.TipoMercanciaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipomercancia")
public class TipoMercanciaController {
    private TipoMercanciaService tipoMercanciaService;

    public  TipoMercanciaController (TipoMercanciaService tipoMercanciaService){
        this.tipoMercanciaService=tipoMercanciaService;
    }

    @GetMapping("/")
    public ResponseEntity<List<TipoMercanciaDTO>> GetAllTipoMercancia(){
        return ResponseEntity.ok(tipoMercanciaService.getAllTipoMercancia());
    }
    @GetMapping("/{id}")
    public ResponseEntity<TipoMercanciaDTO> getTipoMercancia(@PathVariable Long id){
        return ResponseEntity.ok(tipoMercanciaService.getTipoMercancia(id));
    }
    @PostMapping("/")
    public ResponseEntity<TipoMercanciaDTO> createTipoMercancia(@RequestBody TipoMercanciaDTO tipoMercanciaDTO){
        return ResponseEntity.ok(tipoMercanciaService.createTipoMercancia(tipoMercanciaDTO));
    }
    @PutMapping("/{id}")
    public ResponseEntity<TipoMercanciaDTO> updateTipoMercancia(@PathVariable Long id,
                                                                @RequestBody TipoMercanciaDTO tipoMercanciaDTO){
        return ResponseEntity.ok(tipoMercanciaService.updateTipoMercancia(id,tipoMercanciaDTO));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<TipoMercanciaDTO> deleteTipoMercancia(@PathVariable Long id){
        return ResponseEntity.ok(tipoMercanciaService.deleteTipoMercancia(id));
    }
}
