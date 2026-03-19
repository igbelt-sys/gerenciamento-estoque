package br.senai.estoque.gerenciamento_estoque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.senai.estoque.gerenciamento_estoque.model.Ativo;
import br.senai.estoque.gerenciamento_estoque.repository.AtivoRepository;

@Service
public class AtivoService {

    private final AtivoRepository ativoRepository;

    public AtivoService(AtivoRepository ativoRepository) {
        this.ativoRepository = ativoRepository;
    }

    public Ativo salvar(Ativo ativo) {
        if (ativo.getNome() == null || ativo.getNome().isBlank()) {
            throw new IllegalArgumentException("Informe o nome do ativo.");
        }

        if (ativo.getNumeroPatrimonio() == null || ativo.getNumeroPatrimonio().isBlank()) {
            throw new IllegalArgumentException("Informe o numero de patrimonio.");
        }

        if (ativo.getLocal() == null || ativo.getLocal().isBlank()) {
            throw new IllegalArgumentException("Informe o local do ativo.");
        }

        return ativoRepository.save(ativo);
    }

    public List<Ativo> listarTodos() {
        return ativoRepository.findAll();
    }

    public void excluir(Long id) {
        if (id == null || !ativoRepository.existsById(id)) {
            throw new IllegalArgumentException("Ativo nao encontrado.");
        }

        ativoRepository.deleteById(id);
    }
}
