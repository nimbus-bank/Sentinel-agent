package tech.hk.sentinel.assistant;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class AssistantService {

    private final ChatClient chatClient;
    private final Resource systemPrompt;

    public AssistantService(
            ChatClient.Builder builder,
            @Value("classpath:/prompts/system.st") Resource systemPrompt) {
        this.chatClient = builder.build();
        this.systemPrompt = systemPrompt;
    }

    public ChatClientResponse ask(String query) {
        return this.chatClient.prompt()
                .system(this.systemPrompt)
                .user(query)
                .call()
                .chatClientResponse();
    }
}
