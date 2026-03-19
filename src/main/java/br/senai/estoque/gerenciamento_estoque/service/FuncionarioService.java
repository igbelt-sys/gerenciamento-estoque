package br.senai.estoque.gerenciamento_estoque.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.senai.estoque.gerenciamento_estoque.model.Funcionario;
import br.senai.estoque.gerenciamento_estoque.repository.FuncionarioAutenticadoRepository;
import br.senai.estoque.gerenciamento_estoque.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final FuncionarioAutenticadoRepository funcionarioAutenticadoRepository;

    public FuncionarioService(
            FuncionarioRepository funcionarioRepository,
            FuncionarioAutenticadoRepository funcionarioAutenticadoRepository) {
        this.funcionarioRepository = funcionarioRepository;
        this.funcionarioAutenticadoRepository = funcionarioAutenticadoRepository;
    }

    public Funcionario salvar(Funcionario funcionario) {
        boolean autorizado = funcionarioAutenticadoRepository.existsByNifAndNomeAndAtivoTrue(
                funcionario.getNif(),
                funcionario.getNome());

        if (!autorizado) {
            throw new IllegalArgumentException("NIF e nome nao estao autorizados para cadastro.");
        }

        if (funcionarioRepository.existsByNif(funcionario.getNif())) {
            throw new IllegalArgumentException("Ja existe um funcionario cadastrado com este NIF.");
        }

        return funcionarioRepository.save(funcionario);
    }

    public List<Funcionario> listarTodos() {
        return funcionarioRepository.findAll();
    }

    public boolean login(String nif, String senha) {
        return funcionarioRepository.findByNif(nif)
                .filter(Funcionario::isAtivo)
                .map(funcionario -> funcionario.getSenha().equals(senha))
                .orElse(false);
    }
}
