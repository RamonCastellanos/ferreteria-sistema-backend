package com.ferreteria.repository;
import com.ferreteria.model.MovimientoInventario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Long> {
    @Query(value = """
    SELECT mi.* FROM movimientos_inventario mi
    LEFT JOIN productos p ON p.id = mi.id_producto
    LEFT JOIN usuarios u ON u.id = mi.id_usuario
    WHERE (CAST(:idProducto AS bigint) IS NULL OR p.id = CAST(:idProducto AS bigint))
    AND (CAST(:tipo AS text) IS NULL OR mi.tipo_movimiento = CAST(:tipo AS text))
    AND (CAST(:desde AS timestamp) IS NULL OR mi.created_at >= CAST(:desde AS timestamp))
    AND (CAST(:hasta AS timestamp) IS NULL OR mi.created_at <= CAST(:hasta AS timestamp))
    ORDER BY mi.created_at DESC
    LIMIT :#{#pageable.pageSize} OFFSET :#{#pageable.offset}
""", countQuery = """
    SELECT COUNT(*) FROM movimientos_inventario mi
    LEFT JOIN productos p ON p.id = mi.id_producto
    WHERE (CAST(:idProducto AS bigint) IS NULL OR p.id = CAST(:idProducto AS bigint))
    AND (CAST(:tipo AS text) IS NULL OR mi.tipo_movimiento = CAST(:tipo AS text))
    AND (CAST(:desde AS timestamp) IS NULL OR mi.created_at >= CAST(:desde AS timestamp))
    AND (CAST(:hasta AS timestamp) IS NULL OR mi.created_at <= CAST(:hasta AS timestamp))
""", nativeQuery = true)
    Page<MovimientoInventario> buscarConFiltros(
            @Param("idProducto") Long idProducto,
            @Param("tipo") String tipo,
            @Param("desde") LocalDateTime desde,
            @Param("hasta") LocalDateTime hasta,
            Pageable pageable
    );

    @Query("SELECT m FROM MovimientoInventario m WHERE m.producto.id = :idProducto ORDER BY m.createdAt DESC")
    List<MovimientoInventario> findByProductoId(@Param("idProducto") Long idProducto);
}