package ma.enset.chatbot;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class ChatController {
    private final ChatClient chatClient;
    private final ToolCallbackProvider tools;

    public ChatController(ChatClient.Builder builder, ToolCallbackProvider tools) {
        this.tools = tools;
        this.chatClient = builder
                .defaultSystem("Tu es l'assistant d'une banque. Tu reponds aux questions des clients sur leurs beneficiaires et leurs virements en utilisant les outils disponibles. Les montants sont en dirhams (DH).")
                .defaultToolCallbacks(tools)
                .build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String query) {
        return chatClient.prompt().user(query).call().content();
    }

    @GetMapping("/tools")
    public List<String> tools() {
        return Arrays.stream(tools.getToolCallbacks()).map(ToolCallback::getToolDefinition).map(d -> d.name()).toList();
    }
}
