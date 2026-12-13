package mx.unam.dgtic.Proyecto.service.proveedor;

import mx.unam.dgtic.Proyecto.model.proveedor.dto.ProveedorDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProveedorService {
    public List<ProveedorDTO> getAllProveedor();
    public ProveedorDTO getProveedor(Long id);
    public ProveedorDTO createProveedor(ProveedorDTO proveedorDTO);
    public ProveedorDTO updateProveedor(Long id,ProveedorDTO proveedorDTO);
    public ProveedorDTO deleteProveedor(Long id);

}
