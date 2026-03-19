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

import br.senai.estoque.gerenciamento_estoque.model.Categoria;
import br.senai.estoque.gerenciamento_estoque.service.CategoriaService;

@Controller
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping("/app/categorias")
    public String listarCategorias(HttpSession session, Model model) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        if (!model.containsAttribute("categoria")) {
            model.addAttribute("categoria", new Categoria());
        }

        List<Categoria> categorias = categoriaService.listarTodos();
        model.addAttribute("categorias", categorias);
        return "app/categorias";
    }

    @PostMapping("/app/categorias")
    public String salvarCategoria(
            HttpSession session,
            @ModelAttribute Categoria categoria,
            RedirectAttributes redirectAttributes) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        try {
            categoriaService.salvar(categoria);
            redirectAttributes.addFlashAttribute("sucesso", "Categoria cadastrada com sucesso.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            redirectAttributes.addFlashAttribute("categoria", categoria);
        }

        return "redirect:/app/categorias";
    }

    @PostMapping("/app/categorias/{id}/excluir")
    public String excluirCategoria(
            HttpSession session,
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        try {
            categoriaService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Categoria excluida com sucesso.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/app/categorias";
    }
}
