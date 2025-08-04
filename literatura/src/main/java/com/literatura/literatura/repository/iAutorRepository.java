package com.literatura.literatura.repository;

import com.literatura.literatura.modelos.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface iAutorRepository extends JpaRepository<Autor,Long> {
    List<Autor> findAll();


    List<Autor> findByCumpleañosLessThanOrFechaFallecimientoGreaterThanEqual(int añoBuscado, int añoBuscado1);

    Optional<Autor> findFirstByNombreContainsIgnoreCase(String escritor);
}
