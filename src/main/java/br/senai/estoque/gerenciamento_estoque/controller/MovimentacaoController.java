package br.senai.estoque.gerenciamento_estoque.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.senai.estoque.gerenciamento_estoque.model.Movimentacao;
import br.senai.estoque.gerenciamento_estoque.service.MovimentacaoService;

@Controller
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    public MovimentacaoController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    @GetMapping("/app/movimentacoes")
    public String listarMovimentacoes(HttpSession session, Model model) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        if (!model.containsAttribute("movimentacao")) {
            model.addAttribute("movimentacao", new Movimentacao());
        }

        List<Movimentacao> movimentacoes = movimentacaoService.listarTodos();
        model.addAttribute("movimentacoes", movimentacoes);
        return "app/movimentacoes";
    }

    @PostMapping("/app/movimentacoes")
    public String salvarMovimentacao(
            HttpSession session,
            @ModelAttribute Movimentacao movimentacao,
            RedirectAttributes redirectAttributes) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        try {
            movimentacaoService.salvar(movimentacao);
            redirectAttributes.addFlashAttribute("sucesso", "Movimentacao cadastrada com sucesso.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            redirectAttributes.addFlashAttribute("movimentacao", movimentacao);
        }

        return "redirect:/app/movimentacoes";
    }

    @PostMapping("/app/movimentacoes/{id}/excluir")
    public String excluirMovimentacao(
            HttpSession session,
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        try {
            movimentacaoService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Movimentacao excluida com sucesso.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/app/movimentacoes";
    }
}
