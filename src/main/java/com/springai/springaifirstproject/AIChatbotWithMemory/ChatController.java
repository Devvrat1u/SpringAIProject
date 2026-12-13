
package com.springai.springaifirstproject.AIChatbotWithMemory;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/home")
    public String home(Model model, HttpSession session) {

        initializeSession(session);

        model.addAttribute("conversationId",
                session.getAttribute("conversationId"));

        return "chatbot/chat";
    }

    @GetMapping("/memoryChatbot")
    public String memoryChatbot(Model model, HttpSession session) {

        initializeSession(session);

        model.addAttribute("conversationId",
                session.getAttribute("conversationId"));

        model.addAttribute("messages",
                session.getAttribute("messages"));

        return "chatbot/memory-chatbot";
    }

    @PostMapping("/list")
    public String list(
            @RequestParam String userMessage,
            Model model,
            HttpSession session) {

        // Get conversation ID from session
        String conversationId =
                (String) session.getAttribute("conversationId");

        // Get previous messages from session
        List<ChatMessage> messageList =
                (List<ChatMessage>) session.getAttribute("messages");

        // Initialize if not available
        if (messageList == null) {
            messageList = new ArrayList<>();
        }

        // Add user message
        messageList.add(new ChatMessage(userMessage, "USER"));

        // Get AI response
        String response = chatService.chat(conversationId, userMessage);

        // Add AI response
        messageList.add(new ChatMessage(response, "AI"));

        // Save updated list in session
        session.setAttribute("messages", messageList);

        // Send data to Thymeleaf
        model.addAttribute("conversationId", conversationId);
        model.addAttribute("messages", messageList);

        return "chatbot/memory-chatbot";
    }

    // Initialize session data
    private void initializeSession(HttpSession session) {

        if (session.getAttribute("conversationId") == null) {

            String conversationId = UUID.randomUUID().toString();

            session.setAttribute("conversationId", conversationId);
            session.setAttribute("messages", new ArrayList<ChatMessage>());

            System.out.println("New Conversation ID: " + conversationId);
        }
    }
}
