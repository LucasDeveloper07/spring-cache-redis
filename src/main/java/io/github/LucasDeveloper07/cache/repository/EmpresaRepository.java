package io.github.LucasDeveloper07.cache.repository;

import io.github.LucasDeveloper07.cache.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}
