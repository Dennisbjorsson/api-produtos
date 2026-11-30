package com.api.produtos.servico;

import java.util.List;
import java.util.Optional;
import com.api.produtos.model.Categoria;
import com.api.produtos.repositorio.CategoriaRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public List<Categoria> saveAll(List<Categoria> categorias) {
        return categoriaRepository.saveAll(categorias);
    }

    public void delete(Categoria categoria) {
        categoriaRepository.delete(categoria);
    }

    public Optional<Categoria> findById(Long id) {
        return categoriaRepository.findById(id);
    }

}
