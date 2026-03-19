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

import br.senai.estoque.gerenciamento_estoque.model.Ativo;
import br.senai.estoque.gerenciamento_estoque.service.AtivoService;

@Controller
public class AtivoController {

    private final AtivoService ativoService;

    public AtivoController(AtivoService ativoService) {
        this.ativoService = ativoService;
    }

    @GetMapping("/app/ativos")
    public String listarAtivos(HttpSession session, Model model) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        if (!model.containsAttribute("ativo")) {
            model.addAttribute("ativo", new Ativo());
        }

        List<Ativo> ativos = ativoService.listarTodos();
        model.addAttribute("ativos", ativos);
        return "app/ativos";
    }

    @PostMapping("/app/ativos")
    public String salvarAtivo(
            HttpSession session,
            @ModelAttribute Ativo ativo,
            RedirectAttributes redirectAttributes) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        try {
            ativoService.salvar(ativo);
            redirectAttributes.addFlashAttribute("sucesso", "Ativo cadastrado com sucesso.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            redirectAttributes.addFlashAttribute("ativo", ativo);
        }

        return "redirect:/app/ativos";
    }

    @PostMapping("/app/ativos/{id}/excluir")
    public String excluirAtivo(
            HttpSession session,
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        try {
            ativoService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Ativo excluido com sucesso.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/app/ativos";
    }
}
