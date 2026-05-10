package com.arquitectura.backend.Services;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public class GenericService<T, ID> {

    protected final JpaRepository<T, ID> repository;

    public GenericService(JpaRepository<T, ID> repository) {
        this.repository = repository;
    }

    public List<T> listar() {
        return repository.findAll();
    }

    public T guardar(T entity) {
        return repository.save(entity);
    }

    public T buscarPorId(ID id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(ID id) {
        repository.deleteById(id);
    }
}
