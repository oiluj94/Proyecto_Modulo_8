package mx.unam.dgtic.Proyecto.service.tipomercancia;


import mx.unam.dgtic.Proyecto.model.tipomercancia.dto.TipoMercanciaDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TipoMercanciaService {
    public List<TipoMercanciaDTO> getAllTipoMercancia();
    public TipoMercanciaDTO getTipoMercancia(Long id);
    public TipoMercanciaDTO createTipoMercancia(TipoMercanciaDTO tipoMercanciaDTO);
    public TipoMercanciaDTO updateTipoMercancia(Long id,TipoMercanciaDTO tipoMercanciaDTO);
    public TipoMercanciaDTO deleteTipoMercancia(Long id);
}
