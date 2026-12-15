package com.springai.springaifirstproject.NaturalQuery;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SqlService {

    private final ChatClient chatClient;

    public SqlService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public SqlResponse generateSql(
            String databaseType,
            String schema,
            String question) {

        return chatClient.prompt()
                .system("""
                    You are an expert SQL developer.

                    Your task is to convert natural language
                    questions into SQL queries.

                    Rules:
                    1. Generate SQL for the given database.
                    2. Use only the provided table schema.
                    3. Never invent table or column names.
                    4. Generate only SELECT queries.
                    5. Never generate INSERT, UPDATE, DELETE
                       or DROP statements.
                    6. Return a short explanation.

                    Return the result as structured JSON
                    matching the requested response class.
                    """)
                .user("""
                    Database: %s

                    Table Schema:
                    %s

                    User Question:
                    %s
                    """.formatted(databaseType, schema, question))
                .call()
                .entity(SqlResponse.class);
    }
}