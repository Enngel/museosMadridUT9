package tema9.museosMadrid.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import tema9.museosMadrid.model.Museo;
import tema9.museosMadrid.repository.MuseoRepository;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/web")
public class MuseoWebController {
    @Autowired
    private MuseoRepository museoRepository;

    /** GET /web/museos  — listado completo, con búsqueda opcional ?q= */
    @GetMapping("/museos")
    public String listado(
            @RequestParam(required = false, defaultValue = "") String q,
            Model model) {

        List<Museo> museos = q.isBlank()
                ? museoRepository.findAll()
                : museoRepository.findByTitleContainingIgnoreCase(q);

        model.addAttribute("museos", museos);
        model.addAttribute("total", museos.size());
        model.addAttribute("query", q);
        return "listado";
    }

    /** GET /web/museos/{id}  — detalle de un museo */
    @GetMapping("/museos/{id}")
    public String detalle(@PathVariable String id, Model model) {
        Optional<Museo> museo = museoRepository.findById(id);
        if (museo.isEmpty()) return "redirect:/web/museos";
        model.addAttribute("museo", museo.get());
        return "detalle";
    }
}
