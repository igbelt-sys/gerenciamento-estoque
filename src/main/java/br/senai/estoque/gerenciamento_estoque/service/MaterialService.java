package br.senai.estoque.gerenciamento_estoque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.senai.estoque.gerenciamento_estoque.model.Material;
import br.senai.estoque.gerenciamento_estoque.repository.MaterialRepository;

@Service
public class MaterialService {

    private final MaterialRepository materialRepository;

    public MaterialService(MaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    public Material salvar(Material material) {
        if (material.getNome() == null || material.getNome().isBlank()) {
            throw new IllegalArgumentException("Informe o nome do material.");
        }

        if (material.getDescricao() == null || material.getDescricao().isBlank()) {
            throw new IllegalArgumentException("Informe a descricao do material.");
        }

        if (material.getQuantidade() == null || material.getQuantidade() < 0) {
            throw new IllegalArgumentException("Informe uma quantidade valida.");
        }

        return materialRepository.save(material);
    }

    public List<Material> listarTodos() {
        return materialRepository.findAll();
    }

    public void excluir(Long id) {
        if (id == null || !materialRepository.existsById(id)) {
            throw new IllegalArgumentException("Material nao encontrado.");
        }

        materialRepository.deleteById(id);
    }
}
