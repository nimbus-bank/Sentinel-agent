package tech.hk.sentinel.assistant;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/assistant")
@RequiredArgsConstructor
public class AssistantController {

    private final AssistantService service;

    @GetMapping
    public ChatClientResponse ask(@RequestParam String query) {
        return service.ask(query);
    }
}
