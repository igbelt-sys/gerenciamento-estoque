package br.senai.estoque.gerenciamento_estoque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.senai.estoque.gerenciamento_estoque.model.Movimentacao;
import br.senai.estoque.gerenciamento_estoque.repository.MovimentacaoRepository;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;

    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
    }

    public Movimentacao salvar(Movimentacao movimentacao) {
        if (movimentacao.getItem() == null || movimentacao.getItem().isBlank()) {
            throw new IllegalArgumentException("Informe o item da movimentacao.");
        }

        if (movimentacao.getTipo() == null || movimentacao.getTipo().isBlank()) {
            throw new IllegalArgumentException("Informe o tipo da movimentacao.");
        }

        if (movimentacao.getQuantidade() == null || movimentacao.getQuantidade() <= 0) {
            throw new IllegalArgumentException("Informe uma quantidade valida.");
        }

        if (movimentacao.getData() == null || movimentacao.getData().isBlank()) {
            throw new IllegalArgumentException("Informe a data da movimentacao.");
        }

        return movimentacaoRepository.save(movimentacao);
    }

    public List<Movimentacao> listarTodos() {
        return movimentacaoRepository.findAll();
    }

    public void excluir(Long id) {
        if (id == null || !movimentacaoRepository.existsById(id)) {
            throw new IllegalArgumentException("Movimentacao nao encontrada.");
        }

        movimentacaoRepository.deleteById(id);
    }
}
