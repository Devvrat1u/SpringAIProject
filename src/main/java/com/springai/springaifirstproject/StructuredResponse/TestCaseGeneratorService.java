package com.springai.springaifirstproject.StructuredResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.core.convert.support.DefaultConversionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestCaseGeneratorService {
    private final ChatClient chatClient;
    private final ListOutputConverter converter;

    public TestCaseGeneratorService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
        this.converter=new ListOutputConverter(new DefaultConversionService());
    }

    public List<String> generateTestCase(String applicationName,String featureName,String featureDescription, Integer numberOfTestCases){
        String formatInstructions = converter.getFormat();
        String aiResponse = chatClient.prompt()
                .user(u -> u.text("""
                        You are an experienced test case generatorr.
                        Chaeck the requirements provided by the user and identify the requirements.
                        
                        Identify the most improtant requirements test
                        related to:
                        
                        1. Test quality
                        2. Features test cases
                        3. Exception Handling
                        4. Performance
                        5. Readability
                        6. Best practices
                        
                        Requirements for you :
                        {applicationName}
                        {featureName}
                        {featureDescription}
                        {numberOfTestCases}
                        
                        Instructions:
                        - Provide a test cases for the requirements.
                        - Each test case must be short and easy to read sentance.
                        - Do not repeat test cases.
                        - Include numbering.
                        - Do not use commas inside individual requirements.
                        - Return only the list of test cases.
                        
                        Follow these output format instructions:
                        {format} 
                        """)
                        .param("applicationName",applicationName)
                        .param("featureName",featureName)
                        .param("featureDescription",featureDescription)
                        .param("numberOfTestCases",numberOfTestCases)
                        .param("format",formatInstructions)
                )
                .call()
                .content();
        return converter.convert(aiResponse);

    }
}
