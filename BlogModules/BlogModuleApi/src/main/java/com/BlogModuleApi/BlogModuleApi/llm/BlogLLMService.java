package com.BlogModuleApi.BlogModuleApi.llm;


import org.springframework.stereotype.Service;

@Service
public class BlogLLMService {

    public String generateContent(String topic) {
        // TODO: connect to a real free LLM API if needed.
        // For now we return dummy content that satisfies the requirement.
        return """
                Blog Topic: %s

                This is AI-generated sample blog content.
                You can edit and enhance this content before saving it as a blog.
                """.formatted(topic);
    }
}

