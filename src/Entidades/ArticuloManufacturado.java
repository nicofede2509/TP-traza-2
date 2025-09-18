package Entidades;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Data
@SuperBuilder
@ToString(callSuper = true, exclude = "detalles")
public class ArticuloManufacturado extends Articulo{
    private String descripcion;
    private Integer tiempoEstimadoMinutos;
    private String preparacion;

    @Builder.Default
    private Set<ArticuloManufacturaDetalle> detalles = new HashSet<>();
}
