package org.example.controller;

import org.example.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/players")
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    // ================= LIST =================
    @GetMapping
    public String listPlayers(Model model) {

        model.addAttribute("players", playerService.getAllPlayerDetails());
        model.addAttribute("indexers", playerService.getAllIndexers());

        return "index";
    }

    // ================= ADD =================
    @PostMapping("/add")
    public String addPlayer(@RequestParam String name,
                            @RequestParam String age,
                            @RequestParam Integer indexId,
                            @RequestParam Float value) {

        playerService.savePlayer(name, age, indexId, value);
        return "redirect:/players";
    }

    // ================= DELETE =================
    @GetMapping("/delete/{id}")
    public String deletePlayer(@PathVariable Integer id) {
        playerService.deletePlayer(id);
        return "redirect:/players";
    }

    // ================= EDIT (HIỂN THỊ FORM) =================
    @GetMapping("/edit/{id}")
    public String editPlayer(@PathVariable Integer id, Model model) {

        model.addAttribute("player", playerService.getPlayerById(id));
        model.addAttribute("players", playerService.getAllPlayerDetails());
        model.addAttribute("indexers", playerService.getAllIndexers());

        return "index"; // dùng lại index.html
    }

    // ================= UPDATE =================
    @PostMapping("/update")
    public String updatePlayer(@RequestParam Integer id,
                               @RequestParam String name,
                               @RequestParam String age,
                               @RequestParam Integer indexId,
                               @RequestParam Float value) {

        playerService.updatePlayer(id, name, age, indexId, value);
        return "redirect:/players";
    }
}