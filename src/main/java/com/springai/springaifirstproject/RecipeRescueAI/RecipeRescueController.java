package com.springai.springaifirstproject.RecipeRescueAI;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class RecipeRescueController {

    private final RecipeRescueService recipeRescueService;

    public RecipeRescueController(RecipeRescueService recipeRescueService) {
        this.recipeRescueService = recipeRescueService;
    }

    @GetMapping("/recipe-rescue")
    public String showPage() {
        return "recipe-rescue";
    }

    @PostMapping("/recipe-rescue/suggest")
    public String suggestRecipes(
            @RequestParam String ingredients,
            @RequestParam int availableTime,
            Model model) {

        List<RecipeDTO> recipes = recipeRescueService.suggestRecipes(
                ingredients, availableTime
        );

        model.addAttribute("recipes", recipes);
        model.addAttribute("ingredients", ingredients);
        model.addAttribute("availableTime", availableTime);

        return "recipe-rescue";
    }
}