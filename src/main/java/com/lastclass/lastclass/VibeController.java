package com.lastclass.lastclass;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Controller
public class VibeController {

    private final List<VIBE> allVibes = new ArrayList<>();

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("vibe", new VIBE());
        return "index";
    }

    @PostMapping("/result")
    public String processForm(@ModelAttribute VIBE vibe, Model model) {
        vibe.generateVibe(); // generate the personality vibe based on input
        allVibes.add(vibe); // save to global list
        List<VIBE> reversed = new ArrayList<>(allVibes);
        Collections.reverse(reversed); // newest first
        model.addAttribute("allVibes", reversed);
        return "result";
    }

    @PostMapping("/love")
    @ResponseBody
    public String incrementLove(@RequestParam("index") int index) {
        int realIndex = allVibes.size() - 1 - index;
        if (realIndex >= 0 && realIndex < allVibes.size()) {
            VIBE vibe = allVibes.get(realIndex);
            vibe.incrementLoveCount();
            return String.valueOf(vibe.getLoveCount());
        }
        return "0";
    }
}
