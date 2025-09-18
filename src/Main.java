import Entidades.*;
import Repositorios.InMemoryRepository;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        InMemoryRepository<Categoria> repositorioCategoria = new InMemoryRepository();
        InMemoryRepository<ArticuloInsumo> repositorioInsumos = new InMemoryRepository<>();
        InMemoryRepository<ArticuloManufacturado> repositorioManufacturas = new InMemoryRepository<>();

        Categoria pizzas = Categoria.builder().denominacion("Pizzas").id(1L)
                .build();
        repositorioCategoria.save(pizzas);

        Categoria sandwich = Categoria.builder().denominacion("Sandwich").id(2L)
                .build();
        repositorioCategoria.save(sandwich);

        Categoria lomos = Categoria.builder().denominacion("Lomos").id(3L)
                .build();
        repositorioCategoria.save(lomos);

        Categoria insumos = Categoria.builder().denominacion("Insumos").id(4L)
                .build();
        repositorioCategoria.save(insumos);

        UnidadMedida kg = UnidadMedida.builder().denominacion("kg").id(1L)
                .build();
        UnidadMedida litros = UnidadMedida.builder().denominacion("l").id(2L)
                .build();
        UnidadMedida gramos = UnidadMedida.builder().denominacion("g").id(3L)
                .build();


        Articulo sal = ArticuloInsumo.builder()
                .id(1L)
                .denominacion("Sal")
                .precioCompra(1500d)
                .stockMaximo(30)
                .stockActual(27)
                .unidad(kg)
                .esParaElaborar(true)
                .build();

        repositorioInsumos.save((ArticuloInsumo) sal);

        ArticuloInsumo aceite = ArticuloInsumo.builder()
                .id(2L)
                .denominacion("Aceite de girasol")
                .precioCompra(5000d)
                .stockMaximo(70)
                .stockActual(70)
                .unidad(litros)
                .esParaElaborar(true)
                .build();
        repositorioInsumos.save(aceite);
        ArticuloInsumo carne = ArticuloInsumo.builder()
                .id(3L)
                .denominacion("Carne")
                .precioCompra(12000D)
                .stockMaximo(50)
                .stockActual(2)
                .unidad(kg)
                .esParaElaborar(true)
                .build();
        repositorioInsumos.save(carne);

        ArticuloInsumo harina = ArticuloInsumo.builder()
                .id(4L)
                .denominacion("Harina 0000")
                .precioCompra(3400D)
                .stockMaximo(100)
                .stockActual(98)
                .unidad(kg)
                .esParaElaborar(true)
                .build();
        repositorioInsumos.save(harina);

        insumos.getCatArticulos().add(sal);
        insumos.getCatArticulos().add(aceite);
        insumos.getCatArticulos().add(carne);
        insumos.getCatArticulos().add(harina);

        Imagen imagen1 = Imagen.builder().denominacion("Imagen pizza hawaiana 1")
                .id(1L)
                .build();
        Imagen imagen2 = Imagen.builder().denominacion("Imagen pizza hawaiana 2")
                .id(2L)
                .build();
        Imagen imagen3 = Imagen.builder().denominacion("Imagen pizza hawaiana 3")
                .id(3L)
                .build();
        Imagen imagen4 = Imagen.builder().denominacion("Imagen lomo completo 1")
                .id(4L)
                .build();
        Imagen imagen5 = Imagen.builder().denominacion("Imagen lomo completo 2")
                .id(5L)
                .build();
        Imagen imagen6 = Imagen.builder().denominacion("Imagen lomo completo 3")
                .id(6L)
                .build();

        ArticuloManufacturaDetalle detPizza1 = ArticuloManufacturaDetalle.builder()
                .cantidad(1)
                .detalleMateriaPrima((ArticuloInsumo) sal)
                .id(1L)
                .build();
        ArticuloManufacturaDetalle detPizza2 = ArticuloManufacturaDetalle.builder()
                .cantidad(2)
                .detalleMateriaPrima(harina)
                .id(2L)
                .build();
        ArticuloManufacturaDetalle detPizza3 = ArticuloManufacturaDetalle.builder()
                .cantidad(1)
                .detalleMateriaPrima(aceite)
                .id(3L)
                .build();
        ArticuloManufacturaDetalle detLomo1 = ArticuloManufacturaDetalle.builder()
                .cantidad(1)
                .detalleMateriaPrima((ArticuloInsumo) sal)
                .id(4L)
                .build();
        ArticuloManufacturaDetalle detLomo2 = ArticuloManufacturaDetalle.builder()
                .cantidad(1)
                .detalleMateriaPrima(aceite)
                .id(5L)
                .build();
        ArticuloManufacturaDetalle detLomo3 = ArticuloManufacturaDetalle.builder()
                .cantidad(1)
                .detalleMateriaPrima(carne)
                .id(6L)
                .build();

        ArticuloManufacturado pizzaHawaiana = ArticuloManufacturado.builder()
                .denominacion("Pizza che gli italiani odiano")
                .preparacion("Cocinar la masa a alta temperatura y echar todos los ingredientes.")
                .descripcion("Pizza con salsa, queso, jamón cocido y pedazos de ananá")
                .precioVenta(20000D)
                .id(1L)
                .tiempoEstimadoMinutos(15)
                .build();
        pizzas.getCatArticulos().add(pizzaHawaiana);
        repositorioManufacturas.save(pizzaHawaiana);

        ArticuloManufacturado lomoCompleto = ArticuloManufacturado.builder()
                .denominacion("Lomo completo argento")
                .preparacion("Tostar los panes, cocinar la carne y echar todos los ingredientes en el pan.")
                .descripcion("Lomo de carne vacuna con, jamón, queso, huevo, lechuga, tomate, chimichurri y mayonesa de ajo casera.")
                .precioVenta(30000D)
                .id(2L)
                .tiempoEstimadoMinutos(15)
                .build();
        lomos.getCatArticulos().add(lomoCompleto);
        repositorioManufacturas.save(lomoCompleto);

        pizzaHawaiana.getImagenes().add(imagen1);
        pizzaHawaiana.getImagenes().add(imagen2);
        pizzaHawaiana.getImagenes().add(imagen3);
        pizzaHawaiana.getDetalles().add(detPizza1);
        pizzaHawaiana.getDetalles().add(detPizza2);
        pizzaHawaiana.getDetalles().add(detPizza3);

        lomoCompleto.getImagenes().add(imagen4);
        lomoCompleto.getImagenes().add(imagen5);
        lomoCompleto.getImagenes().add(imagen6);
        lomoCompleto.getDetalles().add(detLomo1);
        lomoCompleto.getDetalles().add(detLomo2);
        lomoCompleto.getDetalles().add(detLomo3);


        List<Categoria> categorias = repositorioCategoria.findAll();
        for (Categoria categoria : categorias) {
            System.out.println(categoria);
        }

        System.out.println("\n");

        List<ArticuloInsumo> insumosTotales = repositorioInsumos.findAll();

        for (Articulo articuloInsumo : insumosTotales) {
            if (articuloInsumo instanceof ArticuloInsumo) {
                System.out.println(articuloInsumo);
            }
        }

        System.out.println("\n");

        List<ArticuloManufacturado> articuloManufacturado = repositorioManufacturas.findAll();
        for (Articulo manufactura : articuloManufacturado) {
            if (manufactura instanceof ArticuloManufacturado) {
                System.out.println(manufactura);
            }
        }

        Optional<ArticuloManufacturado> manufac = repositorioManufacturas.findById(1L);
        if (manufac.isPresent()) {
            System.out.println("\nEmpresa encontrada mediante su id:");
            System.out.println("\t" + manufac.get());
        }

        ArticuloManufacturado manufacturaActu = ArticuloManufacturado.builder()
                .denominacion("Pizza con peperoni")
                .id(1L)
                .tiempoEstimadoMinutos(20)
                .categoria(pizzas)
                .descripcion("Pizza con pedazos de salame.")
                .preparacion("Cocinar la masa a fuego fuerte y echar todo encima.")
                .precioVenta(70000D)
                .build();
        repositorioManufacturas.genericUpdate(1L, manufacturaActu);

        Optional<ArticuloManufacturado> actualizacion = repositorioManufacturas.findById(1L);
        if (actualizacion.isPresent()) {
            System.out.println("\nLa pizza ha sido modificada, a continuación de detalla la actualización");
            System.out.println("\t" + actualizacion.get() + "\n");
        }

        repositorioManufacturas.genericDelete(2L);
        Optional<ArticuloManufacturado> eliminacion = repositorioManufacturas.findById(2L);

        if (eliminacion.isEmpty()) {
            System.out.println("Empresa eliminada exitosamente.");
        }
    }
}