package br.senai.estoque.gerenciamento_estoque.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.senai.estoque.gerenciamento_estoque.model.Material;
import br.senai.estoque.gerenciamento_estoque.service.MaterialService;

@Controller
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @GetMapping("/app/materiais")
    public String listarMateriais(HttpSession session, Model model) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        if (!model.containsAttribute("material")) {
            model.addAttribute("material", new Material());
        }

        List<Material> materiais = materialService.listarTodos();
        model.addAttribute("materiais", materiais);
        return "app/materiais";
    }

    @PostMapping("/app/materiais")
    public String salvarMaterial(
            HttpSession session,
            @ModelAttribute Material material,
            RedirectAttributes redirectAttributes) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        try {
            materialService.salvar(material);
            redirectAttributes.addFlashAttribute("sucesso", "Material cadastrado com sucesso.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            redirectAttributes.addFlashAttribute("material", material);
        }

        return "redirect:/app/materiais";
    }

    @PostMapping("/app/materiais/{id}/excluir")
    public String excluirMaterial(
            HttpSession session,
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {
        if (!Boolean.TRUE.equals(session.getAttribute("usuarioLogado"))) {
            return "redirect:/auth/login";
        }

        try {
            materialService.excluir(id);
            redirectAttributes.addFlashAttribute("sucesso", "Material excluido com sucesso.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
        }

        return "redirect:/app/materiais";
    }
}
