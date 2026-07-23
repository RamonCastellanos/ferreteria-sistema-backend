package com.ferreteria.repository;
import com.ferreteria.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findBySku(String sku);

    boolean existsBySku(String sku);

    boolean existsByCodigoBarras(String codigoBarras);

    @Query(value = """
        SELECT p.* FROM productos p
        LEFT JOIN categorias c ON c.id = p.id_categoria
        LEFT JOIN marcas m ON m.id = p.id_marca
        WHERE (CAST(:nombre AS text) IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', CAST(:nombre AS text), '%')))
        AND (CAST(:idCategoria AS bigint) IS NULL OR c.id = CAST(:idCategoria AS bigint))
        AND (CAST(:idMarca AS bigint) IS NULL OR m.id = CAST(:idMarca AS bigint))
        AND (CAST(:activo AS boolean) IS NULL OR p.activo = CAST(:activo AS boolean))
        ORDER BY p.nombre
    """, countQuery = """
        SELECT COUNT(*) FROM productos p
        LEFT JOIN categorias c ON c.id = p.id_categoria
        LEFT JOIN marcas m ON m.id = p.id_marca
        WHERE (CAST(:nombre AS text) IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', CAST(:nombre AS text), '%')))
        AND (CAST(:idCategoria AS bigint) IS NULL OR c.id = CAST(:idCategoria AS bigint))
        AND (CAST(:idMarca AS bigint) IS NULL OR m.id = CAST(:idMarca AS bigint))
        AND (CAST(:activo AS boolean) IS NULL OR p.activo = CAST(:activo AS boolean))
    """, nativeQuery = true)
    Page<Producto> buscarConFiltros(
            @Param("nombre") String nombre,
            @Param("idCategoria") Long idCategoria,
            @Param("idMarca") Long idMarca,
            @Param("activo") Boolean activo,
            Pageable pageable
    );

    @Query("SELECT p FROM Producto p WHERE p.activo = true AND p.stockActual <= p.stockMinimo")
    List<Producto> findProductosBajoStock();

    @Query("""
        SELECT p FROM Producto p
        LEFT JOIN FETCH p.categoria
        LEFT JOIN FETCH p.marca
        WHERE p.activo = true
        ORDER BY p.nombre
    """)
    List<Producto> findAllActivosConDetalle();

    long countByActivoTrue();
}