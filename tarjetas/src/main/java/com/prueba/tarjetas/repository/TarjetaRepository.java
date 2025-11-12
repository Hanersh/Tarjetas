package com.prueba.tarjetas.repository;

import com.prueba.tarjetas.entity.Tarjeta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TarjetaRepository extends JpaRepository<Tarjeta, Long> {

    Optional<Tarjeta> findByIdentificador(String identificador);

    Optional<Tarjeta> findByNumeroValidacion(Integer numeroValidacion);
}
