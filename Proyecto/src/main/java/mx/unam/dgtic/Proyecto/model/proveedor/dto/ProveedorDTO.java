package mx.unam.dgtic.Proyecto.model.proveedor.dto;


import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProveedorDTO {

    private Long idProveedor;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede pasar de 100 caracteres")
    private String nombre;

    @NotNull(message = "Debes indicar el tipo de mercancía")
    @Positive(message = "El tipo de mercancía no es válido")
    private Long idTipo;

    private String nombreTipo;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "\\d{10}", message = "El teléfono debe tener 10 dígitos")
    private String numero;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato válido")
    @Size(max = 60, message = "El correo no puede pasar de 60 caracteres")
    private String correo;

    private boolean activo = true;
}