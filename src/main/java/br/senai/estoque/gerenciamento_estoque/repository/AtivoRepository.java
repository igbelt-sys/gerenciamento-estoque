package br.senai.estoque.gerenciamento_estoque.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.senai.estoque.gerenciamento_estoque.model.Ativo;

public interface AtivoRepository extends JpaRepository<Ativo, Long> {
}
