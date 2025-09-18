package Entidades;


import lombok.Builder;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Data
@SuperBuilder
@ToString(callSuper = true, exclude = "detallesArticulo")
public class ArticuloInsumo extends Articulo{
    private Double precioCompra;
    private Integer stockActual;
    private Integer stockMaximo;
    private Boolean esParaElaborar;

    @Builder.Default
    private Set<ArticuloManufacturaDetalle> detallesArticulo = new HashSet<>();
}
