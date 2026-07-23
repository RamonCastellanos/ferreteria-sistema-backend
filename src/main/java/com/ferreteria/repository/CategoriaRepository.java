package com.ferreteria.repository;

import com.ferreteria.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    @Query("SELECT c FROM Categoria c WHERE c.padre IS NULL AND c.activo = true ORDER BY c.nombre")
    List<Categoria> findRaices();

    List<Categoria> findByActivoTrue();

    boolean existsByNombre(String nombre);
}
