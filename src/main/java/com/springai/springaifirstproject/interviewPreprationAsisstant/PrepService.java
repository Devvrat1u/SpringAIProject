package com.springai.springaifirstproject.interviewPreprationAsisstant;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class PrepService {
    private final ChatClient chatClient;

    public PrepService(ChatClient chatClient){
        this.chatClient = chatClient;
    }

    /***
     .system() → Defines AI's role, behaviour and rules.
     .user() → Provides the actual instructions or question from the user.
     .options() → Controls model parameters such as temperature.
     .call() → Executes the request.
     .content() → Retrieves the generated response.
     */

    public String generateInterviewQuestions(String instruction, String difficulty, String subject) {
        return chatClient.prompt()
                .system("""
                        Act as a technical interviewer.
                        Ask one %s level question about %s.
                        Ask only one question at a time.
                        
                        Follow these rules:
                                        1. If the user says "Start my interview",
                                           generate one relevant interview question.
                                        2. If the user asks about a specific topic,
                                           generate a question about that topic.
                                        3. Ask only one question at a time.
                                        4. Do not provide the answer along with the question.
                                        5. Keep your questions relevant to the selected subject.
                                        6. Maintain a professional interviewer's tone.
                        """.formatted(difficulty, subject))
                .user(instruction)
                .options(GoogleGenAiChatOptions.builder().temperature(0.3))
                .call()
                .content();
    }

    public AnswerEvaluationDTO evaluateAnswer(String question,String subject,String answer) {
        return chatClient.prompt()
                .system("""
                        Act as an experienced technical interviewer.
                        
                        Evaluate the candidate's answer based on the subject: %s.
                        
                        Follow these rules:
                        1. Check whether the answer is technically correct.
                        2. Identify missing important points.
                        3. Mention incorrect information, if any.
                        4. Give a score out of 10.
                        5. Provide suggestions for improvement.
                        6. Be fair and constructive.
                        
                        Use this response format:
                        
                        Score: X/10
                        
                        Strengths:
                        ...
                        
                        Missing Points:
                        ...
                        
                        Improvements:
                        ...
                        """.formatted(subject))
                .user("""
                        Interview Question: %s
                        Candidate's Answer: %s
                        Evaluate my answer.
                        """.formatted(question, answer))
                .options(GoogleGenAiChatOptions.builder()
                        .temperature(0.2))
                .call()
                .entity(AnswerEvaluationDTO.class);
    }
}
