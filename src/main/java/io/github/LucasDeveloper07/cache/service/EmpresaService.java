package io.github.LucasDeveloper07.cache.service;

import io.github.LucasDeveloper07.cache.model.Empresa;
import io.github.LucasDeveloper07.cache.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpresaService {

    private final EmpresaRepository repository;

    @Cacheable("empresas")
    public List<Empresa> findAll() {
        return repository.findAll();
    }
}
