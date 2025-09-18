package Entidades;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Data
@Builder
@ToString(exclude = "catArticulos")
public class Categoria {
    private String denominacion;
    private Long id;

    @Builder.Default
    private Set<Articulo> catArticulos = new HashSet<>();

}
