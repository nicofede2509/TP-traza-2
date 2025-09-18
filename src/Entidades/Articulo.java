package Entidades;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Data
@SuperBuilder
@ToString(exclude = {"categoria", "unidad", "imagenes"})
public abstract class Articulo {
    protected String denominacion;
    protected Double precioVenta;
    protected Long id;

    private Categoria categoria;
    private UnidadMedida unidad;

    @Builder.Default
    private Set<Imagen> imagenes = new HashSet<>();
}
