package com.springai.springaifirstproject.RecipeRescueAI;

import java.util.List;

public class RecipeDTO {

    private String recipeName;
    private String description;
    private List<String> ingredients;
    private List<String> instructions;
    private int preparationTime;
    private String difficulty;
    private List<String> additionalIngredients;

    public String getRecipeName() {
        return recipeName;
    }

    public void setRecipeName(String recipeName) {
        this.recipeName = recipeName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = ingredients;
    }

    public List<String> getInstructions() {
        return instructions;
    }

    public void setInstructions(List<String> instructions) {
        this.instructions = instructions;
    }

    public int getPreparationTime() {
        return preparationTime;
    }

    public void setPreparationTime(int preparationTime) {
        this.preparationTime = preparationTime;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public List<String> getAdditionalIngredients() {
        return additionalIngredients;
    }

    public void setAdditionalIngredients(List<String> additionalIngredients) {
        this.additionalIngredients = additionalIngredients;
    }
}