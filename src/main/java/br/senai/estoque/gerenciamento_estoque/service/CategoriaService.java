package br.senai.estoque.gerenciamento_estoque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.senai.estoque.gerenciamento_estoque.model.Categoria;
import br.senai.estoque.gerenciamento_estoque.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public Categoria salvar(Categoria categoria) {
        if (categoria.getNome() == null || categoria.getNome().isBlank()) {
            throw new IllegalArgumentException("Informe o nome da categoria.");
        }

        if (categoria.getDescricao() == null || categoria.getDescricao().isBlank()) {
            throw new IllegalArgumentException("Informe a descricao da categoria.");
        }

        return categoriaRepository.save(categoria);
    }

    public List<Categoria> listarTodos() {
        return categoriaRepository.findAll();
    }

    public void excluir(Long id) {
        if (id == null || !categoriaRepository.existsById(id)) {
            throw new IllegalArgumentException("Categoria nao encontrada.");
        }

        categoriaRepository.deleteById(id);
    }
}
