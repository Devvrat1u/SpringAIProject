package com.springai.springaifirstproject.RecipeRescueAI;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeRescueService {

    private final ChatClient chatClient;

    public RecipeRescueService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public List<RecipeDTO> suggestRecipes(String ingredients, int availableTime) {

        return chatClient.prompt()
                .system("""
                        You are a creative professional chef.
                        Suggest exactly 3 recipes using the ingredients provided.

                        Consider the user's available cooking time.
                        Prefer recipes that use the available ingredients.
                        Mention additional ingredients only when necessary.
                        Keep instructions simple and practical.
                        Do not suggest recipes that exceed the available time.
                        """)
                .user(userSpec -> userSpec.text("""
                        Available ingredients: {ingredients}

                        Available cooking time: {availableTime} minutes

                        Suggest 3 suitable recipes.
                        """)
                        .param("ingredients", ingredients)
                        .param("availableTime", availableTime))
                .call()
                .entity(new org.springframework.core.ParameterizedTypeReference<List<RecipeDTO>>() {});
    }
}
