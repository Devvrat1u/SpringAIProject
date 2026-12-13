package com.springai.springaifirstproject.BugDetectiveAI;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class BugDetectiveService {

    private final ChatClient chatClient;

    public BugDetectiveService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public BugReportDTO analyzeCode(String code, String errorMessage, String experienceLevel) {

        return chatClient.prompt()
                .system("""
                        You are an expert Java debugging assistant.
                        Analyze the given Java code and identify bugs.

                        Explain the error in simple language.
                        Identify the root cause.
                        Suggest a solution.
                        Provide corrected Java code.
                        Give prevention tips.
                        Add a short humorous developer verdict.

                        Keep the response appropriate for the user's experience level.
                        """)
                .user(userSpec -> userSpec.text("""
                        Analyze this Java code:

                        Code:
                        {code}

                        Error Message:
                        {errorMessage}

                        Experience Level:
                        {experienceLevel}
                        """)
                        .param("code", code)
                        .param("errorMessage", errorMessage)
                        .param("experienceLevel", experienceLevel))
                .call()
                .entity(BugReportDTO.class);
    }
}
