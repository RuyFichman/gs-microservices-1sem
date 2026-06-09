package br.com.fiap.ruy_558183.mare.repository;

import br.com.fiap.ruy_558183.mare.entity.RegistroPesca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroPescaRepository extends JpaRepository<RegistroPesca, Long> {
}
