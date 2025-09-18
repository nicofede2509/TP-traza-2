package Entidades;

import lombok.Data;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
public class ArticuloManufacturaDetalle{
    private Integer cantidad;
    private Long id;

    private ArticuloInsumo detalleMateriaPrima;
    private ArticuloManufacturado detalleProductoFinal;
}
