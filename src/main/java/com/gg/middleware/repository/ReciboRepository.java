package com.gg.middleware.repository;

import com.gg.middleware.persistence.entity.Recibo;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ReciboRepository extends CrudRepository<Recibo,Long> {
    Optional<Recibo> findByNroRecibo(Long numeroRecibo);
}
