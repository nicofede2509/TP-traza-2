package Entidades;

import lombok.Builder;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@Builder
public class UnidadMedida {
    private String denominacion;
    private Long id;

    private Set<Articulo> unidadArticulo = new HashSet<>();
}
