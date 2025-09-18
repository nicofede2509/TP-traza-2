package Entidades;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Imagen {
    private String denominacion;
    private Long id;

    private Articulo articulo;
}
