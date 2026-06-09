package br.com.fiap.ruy_558183.mare.repository;

import br.com.fiap.ruy_558183.mare.entity.Pescador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PescadorRepository extends JpaRepository<Pescador, Long> {

    boolean existsByEmail(String email);

}
