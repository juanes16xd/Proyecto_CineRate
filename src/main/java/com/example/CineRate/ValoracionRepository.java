package com.example.CineRate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ValoracionRepository extends JpaRepository<Valoracion, Long> {

@Query
    ("SELECT v FROM Valoracion v WHERE v.PeliculaID = :peliculaId")
    List<Valoracion> findByPeliculaId(Long peliculaId);
}
